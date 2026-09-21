package com.anthosmasher.arcadedojo;

import javax.swing.*;
import java.awt.*;

public class SpecialRenderer extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

        super.getListCellRendererComponent(list, value, index, false, false);

        setOpaque(true);
        setBorder(null);

        if (isSelected) {
            setForeground(Color.YELLOW);
            setBackground(Color.decode("#363636"));
        } else {
            setForeground(Color.WHITE);
            setBackground(Color.decode("#404040"));
        }

        return this;
    }

}
