package steps;

import models.Trade;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.Hashtable;

public class Step1 extends BaseStep {
    private final Trade trade;

    private JTextField dateField;
    private JComboBox<String> assetComboBox;
    private JComboBox<String> sessionComboBox;

    // NEW: News dropdown
    private JComboBox<String> newsComboBox;

    private JSlider emotionalStateSlider;
    private JLabel emotionalStateValueLabel;

    private JTextArea notesArea;

    public Step1(Trade trade) {
        this.trade = trade;
        initialize();
        loadTradeData();
    }

    private void initialize() {
        setLayout(new BorderLayout());
        setBackground(BLACK_BG);

        JPanel titlePanel = createDarkPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel title = createStyledLabel("STEP 1: JOURNAL DATA", 24, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(title, BorderLayout.CENTER);

        add(titlePanel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BLACK_BG);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // ===== DATE PANEL =====
        JPanel datePanel = createStyledPanel("Date");
        dateField = new JTextField(15);
        styleTextField(dateField);

        JButton todayButton = new JButton("Today");
        styleButton(todayButton);
        todayButton.addActionListener(e -> dateField.setText(LocalDate.now().toString()));

        datePanel.add(dateField);
        datePanel.add(Box.createHorizontalStrut(10));
        datePanel.add(todayButton);

        contentPanel.add(datePanel);
        contentPanel.add(Box.createVerticalStrut(15));

        // ===== ASSET PANEL =====
        JPanel assetPanel = createStyledPanel("Asset");
        String[] assets = {"NAS100", "SPX500", "BTC"};
        assetComboBox = new JComboBox<>(assets);
        styleComboBox(assetComboBox);
        assetPanel.add(assetComboBox);
        contentPanel.add(assetPanel);
        contentPanel.add(Box.createVerticalStrut(15));

        // ===== SESSION PANEL =====
        JPanel sessionPanel = createStyledPanel("Session");
        String[] sessions = {"AM Session", "PM Session"};
        sessionComboBox = new JComboBox<>(sessions);
        styleComboBox(sessionComboBox);
        sessionPanel.add(sessionComboBox);
        contentPanel.add(sessionPanel);
        contentPanel.add(Box.createVerticalStrut(15));

        // ===== NEWS PANEL (NEW) =====
        JPanel newsPanel = createStyledPanel("News");
        String[] newsOptions = {
            "NoNews",
            "Labor Market",
            "Price Development",
            "Production and Business Situation",
            "Real Estate Market",
            "Overall Economic Situation",
            "Bank Holiday"
        };
        newsComboBox = new JComboBox<>(newsOptions);
        styleComboBox(newsComboBox);
        newsComboBox.setSelectedItem("NoNews"); // default
        newsPanel.add(newsComboBox);

        contentPanel.add(newsPanel);
        contentPanel.add(Box.createVerticalStrut(15));

        // ===== EMOTIONAL STATE PANEL =====
        JPanel emotionalPanel = createStyledPanel("Emotional State (1-10)");
        emotionalPanel.setLayout(new BorderLayout(10, 0));

        emotionalStateSlider = new JSlider(1, 10, 5);
        // Base style + override for 1..10
        styleSlider(emotionalStateSlider);
        emotionalStateSlider.setMajorTickSpacing(1);
        emotionalStateSlider.setMinorTickSpacing(1);
        emotionalStateSlider.setSnapToTicks(true);

        // Ensure label table shows 1..10
        Hashtable<Integer, JLabel> labels = new Hashtable<>();
        for (int i = 1; i <= 10; i++) {
            JLabel l = new JLabel(String.valueOf(i));
            l.setForeground(TEXT_WHITE);
            labels.put(i, l);
        }
        emotionalStateSlider.setLabelTable(labels);

        emotionalStateValueLabel = createStyledLabel("5", 16, true);

        emotionalStateSlider.addChangeListener(e ->
            emotionalStateValueLabel.setText(String.valueOf(emotionalStateSlider.getValue()))
        );

        emotionalPanel.add(emotionalStateSlider, BorderLayout.CENTER);
        emotionalPanel.add(emotionalStateValueLabel, BorderLayout.EAST);

        contentPanel.add(emotionalPanel);
        contentPanel.add(Box.createVerticalStrut(15));

        // ===== NOTES PANEL =====
        JPanel notesPanel = createStyledPanel("Notes");
        notesPanel.setLayout(new BorderLayout());

        notesArea = new JTextArea(6, 30);
        styleTextArea(notesArea);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);

        JScrollPane notesScroll = new JScrollPane(notesArea);
        notesScroll.setBorder(BorderFactory.createLineBorder(BLACK_BORDER));
        notesPanel.add(notesScroll, BorderLayout.CENTER);

        contentPanel.add(notesPanel);

        add(contentPanel, BorderLayout.CENTER);
    }

    private void loadTradeData() {
        if (trade.getDate() != null && !trade.getDate().isEmpty()) {
            dateField.setText(trade.getDate());
        } else {
            dateField.setText(LocalDate.now().toString());
        }

        if (trade.getAsset() != null && !trade.getAsset().isEmpty()) {
            assetComboBox.setSelectedItem(trade.getAsset());
        }

        if (trade.getSession() != null && !trade.getSession().isEmpty()) {
            sessionComboBox.setSelectedItem(trade.getSession());
        }


        int es = trade.getEmotionalState();
        if (es >= 1 && es <= 10) {
            emotionalStateSlider.setValue(es);
            emotionalStateValueLabel.setText(String.valueOf(es));
        }

        if (trade.getNotes() != null && !trade.getNotes().isEmpty()) {
            notesArea.setText(trade.getNotes());
        }
    }

    public Trade getUpdatedTrade() {
        trade.setDate(dateField.getText());
        trade.setAsset((String) assetComboBox.getSelectedItem());
        trade.setSession((String) sessionComboBox.getSelectedItem());
        trade.setEmotionalState(emotionalStateSlider.getValue());
        trade.setNotes(notesArea.getText());
        return trade;
    }
}
