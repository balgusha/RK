package org.example.gui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.JTableHeader;

public final class AppStyle {
    // Boutique hotel palette: warm ivory, deep olive and terracotta.
    public static final Color BACKGROUND = new Color(247, 243, 235);
    public static final Color SURFACE = new Color(255, 253, 248);
    public static final Color PRIMARY = new Color(157, 78, 55);
    public static final Color PRIMARY_DARK = new Color(126, 59, 42);
    public static final Color SIDEBAR = new Color(42, 55, 43);
    public static final Color SIDEBAR_HOVER = new Color(61, 78, 61);
    public static final Color ACCENT = new Color(197, 157, 103);
    public static final Color TEXT = new Color(57, 49, 40);
    public static final Color MUTED = new Color(128, 116, 101);
    public static final Color LINE = new Color(226, 216, 201);
    public static final Color WHITE = new Color(255, 253, 248);

    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font TITLE = new Font("Georgia", Font.BOLD, 26);
    public static final Font BRAND = new Font("Georgia", Font.BOLD, 20);

    private AppStyle() {}


    public static void stylePanel(JPanel panel) {
        panel.setBackground(BACKGROUND);
    }

    public static void styleButton(JButton button) {
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFont(BOLD);
        button.setForeground(WHITE);
        button.setBackground(PRIMARY);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 3, 0, PRIMARY_DARK),
                new EmptyBorder(9, 17, 8, 17)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void styleSidebarButton(JButton button) {
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFont(BOLD);
        button.setForeground(new Color(237, 230, 216));
        button.setBackground(SIDEBAR);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(new CompoundBorder(
                new MatteBorder(0, 4, 0, 0, SIDEBAR),
                new EmptyBorder(13, 19, 13, 12)));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 49));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(SURFACE);
        panel.setBorder(new CompoundBorder(
                new LineBorder(LINE, 1, true),
                new EmptyBorder(15, 15, 15, 15)));
    }

    public static void styleTextField(JTextField field) {
        field.setFont(NORMAL);
        field.setForeground(TEXT);
        field.setBackground(SURFACE);
        field.setCaretColor(PRIMARY);
        field.setBorder(new CompoundBorder(
                new LineBorder(LINE, 1, true),
                new EmptyBorder(8, 10, 8, 10)));
    }

    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(NORMAL);
        combo.setBackground(SURFACE);
        combo.setForeground(TEXT);
    }

    public static void styleCheckBox(JCheckBox checkBox) {
        checkBox.setFont(NORMAL);
        checkBox.setForeground(TEXT);
        checkBox.setBackground(SURFACE);
    }

    public static void styleRadioButton(JRadioButton radio) {
        radio.setFont(NORMAL);
        radio.setForeground(TEXT);
        radio.setBackground(SURFACE);
    }

    public static void styleSpinner(JSpinner spinner) {
        spinner.setFont(NORMAL);
        spinner.setBackground(SURFACE);
    }

    public static void styleTextArea(JTextArea area) {
        area.setFont(NORMAL);
        area.setForeground(TEXT);
        area.setBackground(SURFACE);
        area.setCaretColor(PRIMARY);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(8, 9, 8, 9));
    }

    public static void styleProgressBar(JProgressBar bar) {
        bar.setForeground(PRIMARY);
        bar.setBackground(LINE);
        bar.setStringPainted(true);
        bar.setFont(BOLD);
        bar.setBorder(new LineBorder(LINE, 1, true));
    }

    public static void styleTabbedPane(JTabbedPane tabs) {
        tabs.setFont(BOLD);
        tabs.setBackground(SURFACE);
        tabs.setForeground(TEXT);
    }

    public static void styleScrollPane(JScrollPane scroll) {
        scroll.getViewport().setBackground(SURFACE);
        scroll.setBorder(new LineBorder(LINE, 1, true));
    }

    public static void styleTable(JTable table) {
        table.setFont(NORMAL);
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setRowHeight(34);
        table.setSelectionBackground(new Color(238, 224, 204));
        table.setSelectionForeground(TEXT);
        table.setGridColor(new Color(237, 230, 218));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        JTableHeader header = table.getTableHeader();
        header.setFont(BOLD);
        header.setBackground(new Color(232, 222, 205));
        header.setForeground(TEXT);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 38));
        header.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(TITLE);
        label.setForeground(TEXT);
        return label;
    }
}
