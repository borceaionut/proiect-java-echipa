package ilusha.UI;

import ilusha.PatineGheata;
import ilusha.Role;
import ilusha.UI.TableModels.EchipamentTableModel;
import ilusha.UI.TableModels.PatineTableModel;
import ilusha.UI.TableModels.RoleTableModel;
import model.EchipamentSportiv;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

public class ResultPane extends JFrame {

    public ResultPane(List<EchipamentSportiv> esList ,List<Role> roleList, List<PatineGheata> patineList) {
        List<EchipamentSportiv> safeEchipament = esList != null ? esList : Collections.emptyList();
        List<Role> safeRole = roleList != null ? roleList : List.of();
        List<PatineGheata> safePatine = patineList != null ? patineList : List.of();

        setTitle("Rezultate Căutare");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(980, 540);
        setMinimumSize(new Dimension(780, 420));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 12));
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        root.setBackground(new Color(248, 249, 251));

        // Header
        JPanel headerPanel = getHeaderPanel(safeEchipament, safeRole, safePatine);
        root.add(headerPanel, BorderLayout.NORTH);

        // Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JPanel echipamentTab = createEquipmentTab(
                EchipamentSportiv.CLASS_NAME,
                safeEchipament,
                new EchipamentTableModel(esList)
        );

        JPanel roleTab = createEquipmentTab(
                "Role",
                safeRole,
                new RoleTableModel(safeRole)
        );
        JPanel patineTab = createEquipmentTab(
                "PatineGheata",
                safePatine,
                new PatineTableModel(safePatine)
        );

        tabbedPane.addTab(EchipamentSportiv.CLASS_NAME + "(" + safeEchipament.size() + ")", echipamentTab);
        tabbedPane.addTab("Role (" + safeRole.size() + ")", roleTab);
        tabbedPane.addTab("Patine de gheață (" + safePatine.size() + ")", patineTab);


        root.add(tabbedPane, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footerPanel.setOpaque(false);

        JButton closeButton = new JButton("Închide");
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        closeButton.setFocusPainted(false);
        closeButton.setPreferredSize(new Dimension(110, 34));
        closeButton.addActionListener(e -> dispose());

        footerPanel.add(closeButton);
        root.add(footerPanel, BorderLayout.SOUTH);

        // Închide fereastra și la apăsarea tastei ESC
        getRootPane().registerKeyboardAction(
                e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        setContentPane(root);
    }

    private JPanel getHeaderPanel(List<EchipamentSportiv> safeEchipament, List<Role> safeRole, List<PatineGheata> safePatine) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("Rezultate căutare");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(new Color(30, 35, 45));

        int totalCount = safeEchipament.size() + safeRole.size() + safePatine.size();
        JLabel subtitleLabel = new JLabel("Total echipamente găsite: " + totalCount);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(100, 110, 125));

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(subtitleLabel, BorderLayout.EAST);
        return headerPanel;
    }

    private <T extends EchipamentSportiv> JPanel createEquipmentTab(
            String className,
            List<T> items,
            AbstractTableModel tableModel
    ) {
        JPanel tabPanel = new JPanel(new BorderLayout(0, 10));
        tabPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        tabPanel.setBackground(Color.WHITE);

        JTable table = new JTable(tableModel);
        styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 230)));
        scrollPane.getViewport().setBackground(Color.WHITE);
        tabPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new BorderLayout(10, 0));
        bottomBar.setOpaque(false);

        JLabel countLabel = new JLabel(
                "Elemente afișate: " + items.size() +
                        (items.isEmpty() ? "" : "  •  Selectează un rând pentru instrucțiuni specifice")
        );
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        countLabel.setForeground(new Color(95, 105, 120));

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonsPanel.setOpaque(false);

        JButton questionMarkButton = new JButton("Utilizare");
        JButton infoButton = new JButton("Întreținere");

        URL UsageIconFile = getClass().getResource("/icons/UsageIcon.png");
        if (UsageIconFile == null ) {
            System.err.println("Icon not found! Check path in src/main/resources/");
        } else {
            questionMarkButton.setIcon(new ImageIcon(UsageIconFile));
        }

        URL maintenanceIconFile = getClass().getResource("/icons/maintenanceIcon.png");
        if (maintenanceIconFile == null) {
            System.err.println("Icon not found! Check path in src/main/resources/");
        } else {
            infoButton.setIcon(new ImageIcon(maintenanceIconFile));
        }
        infoButton.setToolTipText("Afișează instrucțiunile de întreținere (getMaintenanceInstructions)");
        infoButton.setFocusPainted(false);

        questionMarkButton.setToolTipText("Afișează instrucțiunile de utilizare (getUsageInstructions)");
        questionMarkButton.setFocusPainted(false);

        infoButton.addActionListener(e -> showInstructionsDialog(
                table,
                items,
                className + " — Instrucțiuni de întreținere",
                EchipamentSportiv::getMaintenanceInstructions
        ));

        questionMarkButton.addActionListener(e -> showInstructionsDialog(
                table,
                items,
                className + " — Instrucțiuni de utilizare",
                EchipamentSportiv::getUsageInstructions
        ));

        buttonsPanel.add(infoButton);
        buttonsPanel.add(questionMarkButton);

        bottomBar.add(countLabel, BorderLayout.WEST);
        bottomBar.add(buttonsPanel, BorderLayout.EAST);
        tabPanel.add(bottomBar, BorderLayout.SOUTH);

        return tabPanel;
    }

    private <T extends EchipamentSportiv> void showInstructionsDialog(
            JTable table,
            List<T> items,
            String dialogTitle,
            Function<T, String> instructionExtractor
    ) {
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nu există niciun element în această categorie.",
                    dialogTitle,
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int selectedViewRow = table.getSelectedRow();
        int modelRow = (selectedViewRow >= 0) ? table.convertRowIndexToModel(selectedViewRow) : 0;
        T target = items.get(modelRow);

        String instructions = instructionExtractor.apply(target);
        if (instructions == null || instructions.isBlank()) {
            instructions = "Nu există instrucțiuni disponibile pentru " + target.getName() + ".";
        }

        JTextArea textArea = new JTextArea(instructions);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textArea.setBackground(new Color(250, 250, 252));
        textArea.setBorder(new EmptyBorder(8, 10, 8, 10));

        JScrollPane textScroll = new JScrollPane(textArea);
        textScroll.setPreferredSize(new Dimension(140, 60)); // CHnaged dimensions in 3 times

        JOptionPane.showMessageDialog(
                this,
                textScroll,
                dialogTitle + " (" + target.getName() + ")",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    private void styleTable(JTable table) {
        table.setAutoCreateRowSorter(true);
        table.setRowHeight(28);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(true);
        table.setGridColor(new Color(235, 238, 242));
        table.setIntercellSpacing(new Dimension(8, 0));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(241, 244, 249));
        header.setForeground(new Color(35, 42, 55));
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setReorderingAllowed(false);

        // Renderer cu zebra-striping + evidențiere coloană Name + Da/Nu pentru Boolean
        DefaultTableCellRenderer stripedRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column
            ) {
                Object displayValue = value;
                if (value instanceof Boolean b) {
                    displayValue = b ? "Da" : "Nu";
                }

                Component c = super.getTableCellRendererComponent(tbl, displayValue, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 252));
                    if (value instanceof Boolean b) {
                        c.setForeground(b ? new Color(22, 128, 61) : new Color(130, 138, 150));
                    } else {
                        c.setForeground(new Color(30, 35, 45));
                    }
                }

                // Prima coloană (Name) este identificatorul -> font Bold
                if (column == 0) {
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                }

                setHorizontalAlignment((value instanceof Number || value instanceof Boolean)
                        ? SwingConstants.CENTER
                        : SwingConstants.LEFT);

                return c;
            }
        };

        table.setDefaultRenderer(Object.class, stripedRenderer);
        table.setDefaultRenderer(Number.class, stripedRenderer);
        table.setDefaultRenderer(Boolean.class, stripedRenderer);
    }
}