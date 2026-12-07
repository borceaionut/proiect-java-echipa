package ilusha.UI;

import ilusha.MyFilter;
import ilusha.PatineGheata;
import ilusha.Role;
import model.EchipamentSportiv;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.*;
import java.util.List;
import static ilusha.MyFilter.readRange;

public class MainMenu extends JFrame {

    // Equipment type buttons (only one can be true at a time)
    private final ThreeDToggleButton sportEquipBtn = new ThreeDToggleButton(EchipamentSportiv.CLASS_NAME);
    private final ThreeDToggleButton rollerSkatesBtn = new ThreeDToggleButton(Role.CLASS_NAME);
    private final ThreeDToggleButton iceSkatesBtn = new ThreeDToggleButton(PatineGheata.CLASS_NAME);

    // Filters available per selected equipment type
    private final Map<String, List<String>> filtersByType = new LinkedHashMap<>();
    private final Set<String> activeFilterNames = new LinkedHashSet<>();
    private final List<FilterRow> activeFilterRows = new ArrayList<>();

    private final JPanel dynamicFiltersPanel = new JPanel();
    private final JButton addFilterBtn = new JButton("+");

    private final List<EchipamentSportiv> echipamentSportivList;
    private final List<Role> roleList;
    private final List<PatineGheata> pGList;

    public MainMenu(
            List<EchipamentSportiv> echipamentSportivList,
            List<Role> roleList,
            List<PatineGheata> pGList) {
        super("Main menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(580, 440);
        setLocationRelativeTo(null);
        this.echipamentSportivList = echipamentSportivList;
        this.roleList = roleList;
        this.pGList = pGList;

        initFilterDefinitions();

        JPanel rootPane = new JPanel();
        rootPane.setLayout(new BorderLayout(0, 18));
        rootPane.setBorder(new EmptyBorder(20, 24, 20, 24));
        rootPane.setBackground(new Color(248, 249, 250));
        setContentPane(rootPane);

        rootPane.add(buildHeader(), BorderLayout.NORTH);
        rootPane.add(buildCenterContent(), BorderLayout.CENTER);
        rootPane.add(buildFooter(), BorderLayout.SOUTH);
    }

    private void initFilterDefinitions() {
        filtersByType.put(EchipamentSportiv.CLASS_NAME, EchipamentSportiv.FILTER_LIST);
        filtersByType.put(Role.CLASS_NAME, Role.FILTER_LIST);
        filtersByType.put(PatineGheata.CLASS_NAME, PatineGheata.FILTER_LIST);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titleBox = new JPanel();
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setOpaque(false);

        JLabel title = new JLabel("SPORT EQUIPMENT");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(30, 34, 40));

        JLabel subtitle = new JLabel("Find equipment that fits your needs");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(new Color(105, 112, 122));

        titleBox.add(title);
        titleBox.add(Box.createVerticalStrut(1));
        titleBox.add(subtitle);

        JLabel menuTag = new JLabel("Main menu");
        menuTag.setFont(new Font("SansSerif", Font.PLAIN, 12));
        menuTag.setForeground(new Color(105, 112, 122));
        menuTag.setVerticalAlignment(SwingConstants.TOP);

        header.add(titleBox, BorderLayout.WEST);
        header.add(menuTag, BorderLayout.EAST);
        return header;
    }

    private JPanel buildCenterContent() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        JLabel typeLabel = new JLabel("EQUIPMENT TYPE");
        typeLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        typeLabel.setForeground(new Color(80, 86, 96));
        typeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 25, 0));
        buttonRow.setOpaque(false);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        // ButtonGroup guarantees strictly one button has boolean state == true
        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(sportEquipBtn);
        typeGroup.add(rollerSkatesBtn);
        typeGroup.add(iceSkatesBtn);

        sportEquipBtn.setSelected(true); // Default active = true

        sportEquipBtn.addActionListener(e -> onEquipmentTypeChanged());
        rollerSkatesBtn.addActionListener(e -> onEquipmentTypeChanged());
        iceSkatesBtn.addActionListener(e -> onEquipmentTypeChanged());

        buttonRow.add(sportEquipBtn);
        buttonRow.add(rollerSkatesBtn);
        buttonRow.add(iceSkatesBtn);

        // FILTERS HEADER + [+] BUTTON
        JPanel filterHeaderRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filterHeaderRow.setOpaque(false);
        filterHeaderRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterHeaderRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        JLabel filterHeading = new JLabel("FILTERS -> fields change with the selected type  ");
        filterHeading.setFont(new Font("SansSerif", Font.BOLD, 11));
        filterHeading.setForeground(new Color(80, 86, 96));

        stylePlusButton(addFilterBtn);
        addFilterBtn.addActionListener(e -> showAvailableFiltersPopup());

        filterHeaderRow.add(filterHeading);
        filterHeaderRow.add(addFilterBtn);

        // --- DYNAMIC FILTER ROWS CONTAINER ---
        dynamicFiltersPanel.setLayout(new BoxLayout(dynamicFiltersPanel, BoxLayout.Y_AXIS));
        dynamicFiltersPanel.setOpaque(false);
        dynamicFiltersPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JScrollPane scrollPane = new JScrollPane(dynamicFiltersPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);

        center.add(typeLabel);
        center.add(Box.createVerticalStrut(8));
        center.add(buttonRow);
        center.add(Box.createVerticalStrut(20));
        center.add(filterHeaderRow);
        center.add(Box.createVerticalStrut(10));
        center.add(scrollPane);

        return center;
    }

    private void stylePlusButton(JButton btn) {
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setVerticalTextPosition(SwingConstants.CENTER);
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setMargin(new Insets(1, 7, 1, 7));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setToolTipText("Add filter");
    }

    private void onEquipmentTypeChanged() {
        // Clear existing filter rows because available fields depend on the selected type
        activeFilterNames.clear();
        activeFilterRows.clear();
        dynamicFiltersPanel.removeAll();
        dynamicFiltersPanel.revalidate();
        dynamicFiltersPanel.repaint();
    }

    private void showAvailableFiltersPopup() {
        String currentType = getSelectedEquipmentType();
        List<String> available = filtersByType.getOrDefault(currentType, Collections.emptyList());

        JPopupMenu popup = new JPopupMenu();
        boolean hasRemaining = false;

        for (String filterName : available) {
            if (!activeFilterNames.contains(filterName)) {
                hasRemaining = true;
                JMenuItem item = new JMenuItem(filterName);
                item.addActionListener(e -> addFilterRow(filterName));
                popup.add(item);
            }
        }

        if (!hasRemaining) {
            JMenuItem emptyItem = new JMenuItem("All filters added");
            emptyItem.setEnabled(false);
            popup.add(emptyItem);
        }

        popup.show(addFilterBtn, 0, addFilterBtn.getHeight());
    }

    private void addFilterRow(String filterName) {
        if (activeFilterNames.contains(filterName)) return;

        activeFilterNames.add(filterName);
        FilterRow row = new FilterRow(filterName, this);
        activeFilterRows.add(row);

        dynamicFiltersPanel.add(row.panel);
        dynamicFiltersPanel.add(Box.createVerticalStrut(8));
        dynamicFiltersPanel.revalidate();
        dynamicFiltersPanel.repaint();
    }

    public void removeFilterRow(FilterRow row) {
        activeFilterNames.remove(row.name);
        activeFilterRows.remove(row);
        dynamicFiltersPanel.removeAll();
        for (FilterRow r : activeFilterRows) {
            dynamicFiltersPanel.add(r.panel);
            dynamicFiltersPanel.add(Box.createVerticalStrut(8));
        }
        dynamicFiltersPanel.revalidate();
        dynamicFiltersPanel.repaint();
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);

        JButton searchBtn = new JButton("Search equipment");
        searchBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBtn.setFocusPainted(false);
        searchBtn.setPreferredSize(new Dimension(150, 28));
        searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBtn.addActionListener(e -> executeSearch());

        footer.add(searchBtn);
        return footer;
    }

    private String getSelectedEquipmentType() {
        if (sportEquipBtn.isSelected()) return EchipamentSportiv.CLASS_NAME;
        if (rollerSkatesBtn.isSelected()) return Role.CLASS_NAME;
        if (iceSkatesBtn.isSelected()) return PatineGheata.CLASS_NAME;
        return EchipamentSportiv.CLASS_NAME;
    }

    private void executeSearch() {
        // Доделать, что наделал ту гемини

        List<EchipamentSportiv> resultESList = new ArrayList<>(echipamentSportivList);
        List<Role> resultRoleList = new ArrayList<>(roleList);
        List<PatineGheata> resultPGList = new ArrayList<>(pGList);

        // Map each active row's field name -> Double[]{min, max}
        Map<String, Object> ranges = new HashMap<>();

        if (activeFilterRows.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No filters were applied — showing all items.",
                    "Search Query",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            try {
                for (FilterRow row : activeFilterRows) {
                    String fieldName = row.name;
                    switch (row.typeOfFilter) {
                        case BOOL -> ranges.put(fieldName, row.boolFilterCheckBox.isSelected());
                        case STRING -> ranges.put(fieldName, row.stringField.getText());
                        case INTEGER -> ranges.put(fieldName, Integer.parseInt(row.integerField.getText()));
                        case DEFAULT -> {
                            Double[] range = readRange(row);
                            ranges.put(fieldName, range);
                        }
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numbers in all min/max fields.",
                        "Invalid Filter Input",
                        JOptionPane.ERROR_MESSAGE
                );
                return; // Stop before opening ResultPane
            }
        }


        // Route ranges to the matching MyFilter method
        switch (getSelectedEquipmentType()) {
            case EchipamentSportiv.CLASS_NAME -> MyFilter.filterEchipamentSportiv(
                    resultESList,
                    (Double[]) ranges.get("Price"),
                    (Double[]) ranges.get("Weight (kg)")
            );
            case Role.CLASS_NAME -> MyFilter.filterRole(
                    resultRoleList,
                    (Double[]) ranges.get("Price range"),
                    (Double[]) ranges.get("Weight (kg)"),
                    (Double[]) ranges.get(Role.FILTER_LIST.get(2)), // Boot size key from FILTER_LIST
                    (Integer) ranges.get(Role.FILTER_LIST.get(3))   // Wrapper Integer, not int
            );
            case PatineGheata.CLASS_NAME -> MyFilter.filterPatineGheata(
                    resultPGList,
                    (Double[]) ranges.get("Price range"),
                    (Double[]) ranges.get("Weight (kg)"),
                    (String) ranges.get("Skate type"),
                    (String) ranges.get("Blade material"),
                    (Boolean) ranges.get("Insulated")              // Wrapper Boolean, not boolean
            );
        }

        // Pass final references into ResultPane

        SwingUtilities.invokeLater(() -> {
            ResultPane window = new ResultPane(resultESList, resultRoleList, resultPGList);
            window.setVisible(true);
        });
    }
}