package tenis_badminton;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class EquipmentGui extends JFrame {
    private final Object[] palete;
    private final Object[] fileu;

    private JTextField paletaPriceField;
    private JTextField paletaWeightField;
    private JTextField paletaMaterialField;
    private JTextArea paletaResultArea;

    private JTextField fileuWidthField;
    private JTextField fileuHeightField;
    private JTextField fileuMaterialField;
    private JTextArea fileuResultArea;

    public EquipmentGui(Object[] palete, Object[] fileu) {
        this.palete = palete != null ? palete : new Object[0];
        this.fileu = fileu != null ? fileu : new Object[0];
        setTitle("Sports Equipment Filter");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Paleta", createPaletaPanel());
        tabs.addTab("Fileu", createFileuPanel());
        add(tabs);
    }

    private JPanel createPaletaPanel(){
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        paletaPriceField = new JTextField();
        paletaWeightField = new JTextField();
        paletaMaterialField = new JTextField();

        form.add(new JLabel("Max price (RON):"));
        form.add(paletaPriceField);
        form.add(new JLabel("Max weight (kg):"));
        form.add(paletaWeightField);
        form.add(new JLabel("Blade material (empty = any):"));
        form.add(paletaMaterialField);

        JButton showAllBtn = new JButton("Show All");
        JButton filterBtn = new JButton("Filter");
        form.add(showAllBtn);
        form.add(filterBtn);

        paletaResultArea = new JTextArea();
        paletaResultArea.setEditable(false);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(paletaResultArea), BorderLayout.CENTER);

        showAllBtn.addActionListener(e -> showAll(palete, paletaResultArea));
        filterBtn.addActionListener(e -> filterPalete());

        showAll(palete, paletaResultArea);
        return panel;

    }

    private JPanel createFileuPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        fileuWidthField = new JTextField();
        fileuHeightField = new JTextField();
        fileuMaterialField = new JTextField();

        form.add(new JLabel("Max width (m):"));
        form.add(fileuWidthField);
        form.add(new JLabel("Max height (m):"));
        form.add(fileuHeightField);
        form.add(new JLabel("Mesh material (empty = any):"));
        form.add(fileuMaterialField);

        JButton showAllBtn = new JButton("Show All");
        JButton filterBtn = new JButton("Filter");
        form.add(showAllBtn);
        form.add(filterBtn);

        fileuResultArea = new JTextArea();
        fileuResultArea.setEditable(false);

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(fileuResultArea), BorderLayout.CENTER);

        showAllBtn.addActionListener(e -> showAll(fileu, fileuResultArea));
        filterBtn.addActionListener(e -> filterFileu());

        showAll(fileu, fileuResultArea);
        return panel;
    }

    private void showAll(Object[] collection, JTextArea area){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < collection.length; i++){
            sb.append("[").append(i).append("] ").append(collection[i]).append("\n");
        }
        area.setText(sb.toString());
    }

    private void filterPalete() {
        BigDecimal maxPrice;
        double maxWeight;

        try {
            maxPrice = new BigDecimal(paletaPriceField.getText().trim());
            maxWeight = Double.parseDouble(paletaWeightField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number!");
            return;
        }

        String material = paletaMaterialField.getText().trim();
        String result = "";
        boolean found = false;

        for (int i = 0; i < palete.length; i++) {
            if (palete[i] instanceof Paleta paleta) {
                if (paleta.getPrice().compareTo(maxPrice) <= 0
                        && paleta.getWeightKg() <= maxWeight
                        && (material.isEmpty() || paleta.getBladeMaterial().equalsIgnoreCase(material))) {
                    result += "palete[" + i + "] = " + paleta + "\n";
                    found = true;
                }
            }
        }

        if (!found) {
            paletaResultArea.setText("No paddles match the conditions.");
        } else {
            paletaResultArea.setText(result);
        }
    }
    private void filterFileu() {
        double maxWidth;
        double maxHeight;

        try {
            maxWidth = Double.parseDouble(fileuWidthField.getText().trim());
            maxHeight = Double.parseDouble(fileuHeightField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number!");
            return;
        }

        String material = fileuMaterialField.getText().trim();
        String result = "";
        boolean found = false;

        for (int i = 0; i < fileu.length; i++) {
            if (fileu[i] instanceof Fileu net) {
                if (net.getWidthM() <= maxWidth
                        && net.getHeightM() <= maxHeight
                        && (material.isEmpty() || net.getMeshMaterial().equalsIgnoreCase(material))) {
                    result += "fileu[" + i + "] = " + net + "\n";
                    found = true;
                }
            }
        }

        if (!found) {
            fileuResultArea.setText("No nets match the conditions.");
        } else {
            fileuResultArea.setText(result);
        }
    }
}


