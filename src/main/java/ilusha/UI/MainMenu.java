package ilusha.UI;

import ilusha.MyFilter;
import ilusha.PatineGheata;
import ilusha.Role;
import model.EchipamentSportiv;
import model.FilterSpec;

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
    private final Map<String, List<FilterSpec>> filtersByType = new LinkedHashMap<>();

    private final JPanel dynamicFiltersPanel = new JPanel();
    private final JButton addFilterBtn = new JButton("+");

    private final List<EchipamentSportiv> echipamentSportivList;
    private final List<Role> roleList;
    private final List<PatineGheata> pGList;
    // Equipment type -> (Filter label -> FilterRow)
    private final Map<String, Map<FilterSpec, FilterRow>> rowsByType = new LinkedHashMap<>();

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
        filtersByType.put(EchipamentSportiv.CLASS_NAME, EchipamentSportiv.FILTERS);
        filtersByType.put(Role.CLASS_NAME, Role.FILTERS);
        filtersByType.put(PatineGheata.CLASS_NAME, PatineGheata.FILTERS);

        rowsByType.put(EchipamentSportiv.CLASS_NAME, new LinkedHashMap<>());
        rowsByType.put(Role.CLASS_NAME, new LinkedHashMap<>());
        rowsByType.put(PatineGheata.CLASS_NAME, new LinkedHashMap<>());
    }

    private Map<FilterSpec, FilterRow> currentRows() {
        return rowsByType.get(getSelectedEquipmentType());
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
        rebuildFiltersPanel(); // Just swaps visible rows; keeps stored rows intact
    }

    private void rebuildFiltersPanel() {
        dynamicFiltersPanel.removeAll();
        for (FilterRow row : currentRows().values()) {
            dynamicFiltersPanel.add(row.panel);
            dynamicFiltersPanel.add(Box.createVerticalStrut(8));
        }
        dynamicFiltersPanel.revalidate();
        dynamicFiltersPanel.repaint();
    }

    private void addFilterRow(FilterSpec spec) {
        Map<FilterSpec, FilterRow> rows = currentRows();
        if (rows.containsKey(spec)) return;

        rows.put(spec, new FilterRow(spec, this));
        rebuildFiltersPanel();
    }

    public void removeFilterRow(FilterRow row) {
        currentRows().remove(row.spec);
        rebuildFiltersPanel();
    }

    // Remove unused activeFilterNames and activeFilterRows fields, and update showAvailableFiltersPopup():
    private void showAvailableFiltersPopup() {
        String currentType = getSelectedEquipmentType();
        List<FilterSpec> available = filtersByType.getOrDefault(currentType, Collections.emptyList());
        Map<FilterSpec, FilterRow> rows = currentRows();

        JPopupMenu popup = new JPopupMenu();
        boolean hasRemaining = false;

        for (FilterSpec spec : available) {
            if (!rows.containsKey(spec)) {
                hasRemaining = true;
                JMenuItem item = new JMenuItem(spec.label());
                item.addActionListener(e -> addFilterRow(spec));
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

    private Map<FilterSpec, Object> extractRowValues(Collection<FilterRow> rows) {
        Map<FilterSpec, Object> values = new HashMap<>();
        for (FilterRow row : rows) {
            switch (row.spec.type()) {
                case BOOL -> values.put(row.spec, row.boolFilterCheckBox.isSelected());
                case STRING -> values.put(row.spec, row.stringField.getText());
                case INTEGER -> {
                    String text = row.integerField.getText().trim();
                    values.put(row.spec, text.isEmpty() ? null : Integer.parseInt(text));
                }
                case DEFAULT -> values.put(row.spec, readRange(row));
            }
        }
        return values;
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
        boolean noFiltersAnywhere = rowsByType.values().stream().allMatch(Map::isEmpty);
        if (noFiltersAnywhere) {
            JOptionPane.showMessageDialog(
                    this,
                    "No filters were applied — showing all items.",
                    "Search Query",
                    JOptionPane.WARNING_MESSAGE
            );

            List<EchipamentSportiv> allEs = new ArrayList<>(echipamentSportivList);
            List<Role> allRole = new ArrayList<>(roleList);
            List<PatineGheata> allPG = new ArrayList<>(pGList);

            SwingUtilities.invokeLater(() -> {
                ResultPane window = new ResultPane(allEs, allRole, allPG);
                window.setVisible(true);
            });
            return;
        }

        List<EchipamentSportiv> resultESList = null;
        List<Role> resultRoleList = null;
        List<PatineGheata> resultPGList = null;

        try {
            Map<FilterSpec, FilterRow> esRows = rowsByType.get(EchipamentSportiv.CLASS_NAME);
            if (!esRows.isEmpty()) {
                Map<FilterSpec, Object> vals = extractRowValues(esRows.values());
                resultESList = new ArrayList<>(echipamentSportivList);
                MyFilter.filterEchipamentSportiv(
                        resultESList,
                        (Double[]) vals.get(EchipamentSportiv.PRICE),
                        (Double[]) vals.get(EchipamentSportiv.WEIGHT)
                );
            }

            Map<FilterSpec, FilterRow> roleRows = rowsByType.get(Role.CLASS_NAME);
            if (!roleRows.isEmpty()) {
                Map<FilterSpec, Object> vals = extractRowValues(roleRows.values());
                resultRoleList = new ArrayList<>(roleList);
                MyFilter.filterRole(
                        resultRoleList,
                        (Double[]) vals.get(EchipamentSportiv.PRICE),
                        (Double[]) vals.get(EchipamentSportiv.WEIGHT),
                        (Double[]) vals.get(Role.BOOT_SIZE),
                        (Integer) vals.get(Role.WHEELS_PER_SKATE)
                );
            }

            Map<FilterSpec, FilterRow> pgRows = rowsByType.get(PatineGheata.CLASS_NAME);
            if (!pgRows.isEmpty()) {
                Map<FilterSpec, Object> vals = extractRowValues(pgRows.values());
                resultPGList = new ArrayList<>(pGList);
                MyFilter.filterPatineGheata(
                        resultPGList,
                        (Double[]) vals.get(EchipamentSportiv.PRICE),
                        (Double[]) vals.get(EchipamentSportiv.WEIGHT),
                        (String) vals.get(PatineGheata.SKATE_TYPE),
                        (String) vals.get(PatineGheata.BLADE_MATERIAL),
                        (Boolean) vals.get(PatineGheata.INSULATED)
                );
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers in all numeric filter fields.",
                    "Invalid Filter Input",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        List<EchipamentSportiv> finalEs = resultESList;
        List<Role> finalRole = resultRoleList;
        List<PatineGheata> finalPG = resultPGList;

        SwingUtilities.invokeLater(() -> {
            ResultPane window = new ResultPane(finalEs, finalRole, finalPG);
            window.setVisible(true);
        });
    }
}