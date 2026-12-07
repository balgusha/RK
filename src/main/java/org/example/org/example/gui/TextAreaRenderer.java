
package org.example.gui;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class TextAreaRenderer extends JTextArea implements TableCellRenderer {

    public TextAreaRenderer() {
        setLineWrap(true);
        setWrapStyleWord(true);
        setOpaque(true);
        setFont(new Font("Segoe UI", Font.PLAIN, 14));
        setBorder(BorderFactory.createEmptyBorder(4, 5, 4, 5));
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        setText(value == null ? "" : value.toString());

        setForeground(isSelected
                ? table.getSelectionForeground()
                : table.getForeground());

        setBackground(isSelected
                ? table.getSelectionBackground()
                : table.getBackground());

        int width = table.getColumnModel()
                .getColumn(column).getWidth();

        setSize(width, Short.MAX_VALUE);

        return this;
    }
}
