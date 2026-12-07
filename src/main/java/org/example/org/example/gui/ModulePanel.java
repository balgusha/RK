
package org.example.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.event.TableColumnModelListener;
import javax.swing.event.TableColumnModelEvent;
import java.awt.*;
import java.util.List;
import javax.swing.event.ChangeEvent;

public class ModulePanel extends JPanel {

    private final String module;
    private final DefaultTableModel model;
    private final JTable table;

    private final Runnable addAction;
    private final Runnable editAction;
    private final Runnable deleteAction;
    private final Runnable refreshAction;

    public ModulePanel(String module, String[] columns,
                       Runnable addAction, Runnable editAction,
                       Runnable deleteAction, Runnable refreshAction) {

        this.module = module;
        this.addAction = addAction;
        this.editAction = editAction;
        this.deleteAction = deleteAction;
        this.refreshAction = refreshAction;

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));
        AppStyle.stylePanel(this);

        // HEADER
        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);

        heading.add(AppStyle.title(module));
        heading.add(new JLabel(module + " бөлімін басқару"));

        add(heading, BorderLayout.NORTH);

        // TABLE MODEL
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        // TABLE
        table = new JTable(model);
        AppStyle.styleTable(table);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setFillsViewportHeight(true);

        // TEXT WRAPPING - барлық бағандарға
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(new TextAreaRenderer());
        }

        // COLUMN WIDTH өзгергенде биіктікті қайта есептеу
        table.getColumnModel().addColumnModelListener(
                new TableColumnModelListener() {

                    @Override
                    public void columnMarginChanged(ChangeEvent e) {
                        SwingUtilities.invokeLater(
                                () -> updateRowHeights()
                        );
                    }

                    @Override
                    public void columnAdded(TableColumnModelEvent e) {}

                    @Override
                    public void columnRemoved(TableColumnModelEvent e) {}

                    @Override
                    public void columnMoved(TableColumnModelEvent e) {}

                    @Override
                    public void columnSelectionChanged(
                            javax.swing.event.ListSelectionEvent e) {}
                }
        );

        JScrollPane scroll = new JScrollPane(table);
        AppStyle.styleScrollPane(scroll);

        // BUTTONS
        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 5)
        );
        buttons.setOpaque(false);

        if (!"Dashboard".equals(module)) {
            addButton(buttons, "Add", addAction);
            addButton(buttons, "Edit", editAction);
            addButton(buttons, "Delete", deleteAction);
            addButton(buttons, "Refresh", refreshAction);
        } else {
            addButton(buttons, "Refresh", refreshAction);
        }

        // CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);

        center.add(buttons, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
    }

    // BUTTON CREATION
    private void addButton(JPanel panel, String title, Runnable action) {

        JButton button = new JButton(title);

        AppStyle.styleButton(button);

        button.addActionListener(e -> action.run());

        panel.add(button);
    }

    // ROW HEIGHT CALCULATION
    private void updateRowHeights() {

        for (int row = 0; row < table.getRowCount(); row++) {

            int height = 34;

            for (int column = 0;
                 column < table.getColumnCount();
                 column++) {

                TableCellRenderer renderer =
                        table.getCellRenderer(row, column);

                Component component =
                        renderer.getTableCellRendererComponent(
                                table,
                                table.getValueAt(row, column),
                                false,
                                false,
                                row,
                                column
                        );

                int width = table.getColumnModel()
                        .getColumn(column)
                        .getWidth();

                component.setSize(width, Short.MAX_VALUE);

                height = Math.max(
                        height,
                        component.getPreferredSize().height
                );
            }

            table.setRowHeight(row, height);
        }
    }

    // LOAD DATA
    public void setRows(List<Object[]> rows) {

        model.setRowCount(0);

        for (Object[] row : rows) {
            model.addRow(row);
        }

        updateRowHeights();
    }

    // SELECTED ID
    public int getSelectedId() {

        int row = table.getSelectedRow();

        if (row < 0) {
            return -1;
        }

        return Integer.parseInt(
                model.getValueAt(row, 0).toString()
        );
    }

    // SELECTED ROW
    public Object[] getSelectedRow() {

        int row = table.getSelectedRow();

        if (row < 0) {
            return null;
        }

        Object[] values = new Object[model.getColumnCount()];

        for (int c = 0; c < values.length; c++) {
            values[c] = model.getValueAt(row, c);
        }

        return values;
    }
}
