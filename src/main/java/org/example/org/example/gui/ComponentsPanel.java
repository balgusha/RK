package org.example.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ComponentsPanel extends JPanel {
    private final JComboBox<String> roomType = new JComboBox<>(
            new String[]{"Standard", "VIP", "Deluxe"});
    private final JCheckBox breakfast = new JCheckBox("Таңғы ас қосу");
    private final JRadioButton cash = new JRadioButton("Қолма-қол", true);
    private final JRadioButton card = new JRadioButton("Банк картасы");
    private final JSpinner nights = new JSpinner(new SpinnerNumberModel(1, 1, 30, 1));
    private final JTextArea comment = new JTextArea(4, 22);
    private final JProgressBar progress = new JProgressBar(0, 100);
    private final JTabbedPane tabs = new JTabbedPane();

    public ComponentsPanel() {
        setLayout(new BorderLayout(15, 15));
        setBorder(new EmptyBorder(25, 25, 25, 25));
        AppStyle.stylePanel(this);
        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.add(AppStyle.title("Конакуй кызметтеры жане тангы ас"), BorderLayout.WEST);
        add(heading, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(0, 2, 14, 14));
        grid.setOpaque(false);

        JPanel comboCard = createCard("JComboBox");
        AppStyle.styleComboBox(roomType);
        comboCard.add(new JLabel("Нөмір түрі:"));
        comboCard.add(roomType);

        JPanel checkCard = createCard("JCheckBox");
        AppStyle.styleCheckBox(breakfast);
        checkCard.add(breakfast);

        JPanel radioCard = createCard("JRadioButton");
        ButtonGroup paymentGroup = new ButtonGroup();
        paymentGroup.add(cash);
        paymentGroup.add(card);
        AppStyle.styleRadioButton(cash);
        AppStyle.styleRadioButton(card);
        radioCard.add(cash);
        radioCard.add(card);

        JPanel spinnerCard = createCard("JSpinner");
        AppStyle.styleSpinner(nights);
        spinnerCard.add(new JLabel("Тұру мерзімі (түн):"));
        spinnerCard.add(nights);

        JPanel textCard = createCard("JTextArea");
        AppStyle.styleTextArea(comment);
        JScrollPane commentScroll = new JScrollPane(comment);
        AppStyle.styleScrollPane(commentScroll);
        textCard.add(commentScroll);

        JPanel progressCard = createCard("JProgressBar");
        AppStyle.styleProgressBar(progress);
        progress.setValue(65);
        progressCard.add(progress);

        tabs.addTab("Қызметтер", new JLabel("Қонақүйдің қосымша қызметтері", SwingConstants.CENTER));
        tabs.addTab("Ақпарат", new JLabel("Hotel Management System", SwingConstants.CENTER));
        AppStyle.styleTabbedPane(tabs);
        JPanel tabsCard = createCard("JTabbedPane");
        tabsCard.add(tabs);

        grid.add(comboCard);
        grid.add(checkCard);
        grid.add(radioCard);
        grid.add(spinnerCard);
        grid.add(textCard);
        grid.add(progressCard);
        grid.add(tabsCard);
        add(grid, BorderLayout.CENTER);

        JButton submit = new JButton("Submit");
        AppStyle.styleButton(submit);
        submit.addActionListener(e -> showSelectedData());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(submit);
        add(bottom, BorderLayout.SOUTH);
    }

    private JPanel createCard(String title) {
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createTitledBorder(title));
        AppStyle.styleCard(cardPanel);
        return cardPanel;
    }

    private void showSelectedData() {
        String payment = cash.isSelected() ? "Қолма-қол" : "Банк картасы";
        String message = "Нөмір түрі: " + roomType.getSelectedItem()
                + "\\nТаңғы ас: " + (breakfast.isSelected() ? "Иә" : "Жоқ")
                + "\\nТөлем түрі: " + payment
                + "\\nТүн саны: " + nights.getValue()
                + "\\nТүсініктеме: " + comment.getText()
                + "\\nProgress: " + progress.getValue() + "%";
        JOptionPane.showMessageDialog(this, message,
                "Таңдалған мәліметтер", JOptionPane.INFORMATION_MESSAGE);
    }
}
