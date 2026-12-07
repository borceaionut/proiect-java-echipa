package ilusha.UI;

import ilusha.MyFilter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.net.URL;

// Represents one dynamically added filter line: Label [ min ] – [ max ] x
public class FilterRow {
    final String name;
    final JPanel panel;
    final TypeOfFilter typeOfFilter;

    final JTextField minField = new JTextField(4);
    final JTextField maxField = new JTextField(4);
    final JTextField integerField = new JTextField(4);
    JCheckBox boolFilterCheckBox = new JCheckBox();
    final JTextField stringField = new JTextField(8);

    FilterRow(String name, MainMenu mainMenu) {
        this.name = name;
        this.panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        this.panel.setOpaque(false);
        this.panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel label = new JLabel(name);
        label.setFont(new Font("SansSerif", Font.PLAIN, 13));
        label.setPreferredSize(new Dimension(155, 24));

        URL coldUrl = getClass().getResource("/icons/snowflakeIcon.png");
        URL fireUrl = getClass().getResource("/icons/fireIcon.png");

        if (coldUrl == null || fireUrl == null) {
            System.err.println("Icon not found! Check path in src/main/resources/");
        } else {
            boolFilterCheckBox.setFocusPainted(false);
            boolFilterCheckBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            boolFilterCheckBox.setIcon(new ImageIcon(coldUrl));
            boolFilterCheckBox.setSelectedIcon(new ImageIcon(fireUrl));
        }


        JLabel dash = getDash();

        JButton removeBtn = new JButton("×");
        removeBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        removeBtn.setMargin(new Insets(0, 5, 0, 5));
        removeBtn.setBorderPainted(false);
        removeBtn.setContentAreaFilled(false);
        removeBtn.setFocusPainted(false);
        removeBtn.setForeground(new Color(140, 145, 155));
        removeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        removeBtn.setToolTipText("Remove filter");
        removeBtn.addActionListener(e -> mainMenu.removeFilterRow(this));

        panel.add(label);
        if (MyFilter.boolFiltersList.contains(name)) {
            panel.add(boolFilterCheckBox);
            typeOfFilter = TypeOfFilter.BOOL;
        } else if (MyFilter.integerFiltersList.contains(name)) {
            panel.add(integerField);
            typeOfFilter = TypeOfFilter.INTEGER;
        } else if (MyFilter.stringFiltersList.contains(name)) {
            panel.add(stringField);
            typeOfFilter = TypeOfFilter.STRING;
        }else {
            panel.add(minField);
            panel.add(dash);
            panel.add(maxField);
            typeOfFilter = TypeOfFilter.DEFAULT;
        }
        panel.add(removeBtn);
    }

    private JLabel getDash() {
        JLabel dash = new JLabel("–") {
            @Override
            public String getToolTipText(MouseEvent event) {
                String minValue = minField.getText();
                String maxValue = maxField.getText();
                if (!minValue.isBlank() && !maxValue.isBlank()) {
                    return Double.parseDouble(minValue) > Double.parseDouble(maxValue) ?
                            "Maybe try them in reverse":"Gooooooood!";
                }
                return "";
            }
        };

        dash.setToolTipText("");
        dash.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return dash;
    }

    public JTextField getMinField() {
        return minField;
    }

    public JTextField getMaxField() {
        return maxField;
    }


    public JTextField getStringField() {
        return stringField;
    }

    public JCheckBox getBoolFilterCheckBox() {
        return boolFilterCheckBox;
    }

    public JTextField getIntegerField() {
        return integerField;
    }

}