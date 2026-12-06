package ilusha.UI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicToggleButtonUI;
import java.awt.*;

// Custom 3D pushable toggle button with raised (false) and sunken (true) bevel states
    public class ThreeDToggleButton extends JToggleButton {
        private static final Color UNPRESSED_BG = new Color(238, 240, 243);
        private static final Color PRESSED_BG = new Color(214, 224, 238);

        ThreeDToggleButton(String text) {
            super(text);
            setUI(new BasicToggleButtonUI());
            setFocusPainted(false);
            setOpaque(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setFont(new Font("SansSerif", Font.PLAIN, 12));
            update3DState();

            addItemListener(e -> update3DState());
        }

        private void update3DState() {
            if (isSelected()) {
                // Pressed (true): sunken 3D bevel + shifted inner padding
                setBackground(PRESSED_BG);
                setFont(getFont().deriveFont(Font.BOLD));
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createBevelBorder(BevelBorder.LOWERED),
                        new EmptyBorder(7, 15, 5, 13)
                ));
            } else {
                // Unpressed (false): raised 3D bevel
                setBackground(UNPRESSED_BG);
                setFont(getFont().deriveFont(Font.PLAIN));
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createBevelBorder(BevelBorder.RAISED),
                        new EmptyBorder(6, 14, 6, 14)
                ));
            }
        }
}
