package steps;

import models.Trade;
import javax.swing.*;
import java.awt.*;

public class Step4 extends BaseStep {
    private JRadioButton priceYes, priceNo;
    private JLabel rrValueLabel;
    private JComboBox<String> qualityCombo;
    
    private Trade trade;
    
    public Step4(Trade trade) {
        this.trade = trade;
        initUI();
        updateRRDisplay();
    }
    
    private void initUI() {
        // Black Theme initialisieren
        initBlackTheme();
        setLayout(new BorderLayout(10, 10));
        
        // ===== TITLE PANEL =====
        JPanel titlePanel = createDarkPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel title = createStyledLabel("STEP 4: ENTRY VALIDATION", 24, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(title, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        
        // ===== MAIN CONTENT PANEL =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BLACK_BG);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 1. PRICE ABOVE 61.8%
        gbc.gridx = 0; 
        gbc.gridy = 0;
        JLabel priceLabel = createStyledLabel("Price above 61.8% of last range:", 14, true);
        content.add(priceLabel, gbc);
        
        gbc.gridx = 1;
        ButtonGroup priceGroup = new ButtonGroup();
        JPanel pricePanel = createDarkPanel();
        pricePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 0));
        
        priceYes = new JRadioButton("[OK] Yes");
        priceNo = new JRadioButton("[NO] No");
        
        styleRadioButton(priceYes);
        styleRadioButton(priceNo);
        priceYes.setForeground(SUCCESS_GREEN);
        priceNo.setForeground(ERROR_RED);
        
        priceGroup.add(priceYes);
        priceGroup.add(priceNo);
        pricePanel.add(priceYes);
        pricePanel.add(priceNo);
        content.add(pricePanel, gbc);
        
        // 2. EXPECTED RISK/REWARD (ANZEIGE)
        gbc.gridx = 0; 
        gbc.gridy++;
        JLabel rrLabel = createStyledLabel("Expected Risk/Reward:", 14, true);
        content.add(rrLabel, gbc);
        
        gbc.gridx = 1;
        JPanel rrPanel = createDarkPanel();
        rrPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        
        rrValueLabel = new JLabel("0.00");
        rrValueLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        // Update Button fuer RR
        JButton updateRRBtn = new JButton(" Update RR");
        styleButton(updateRRBtn);
        updateRRBtn.addActionListener(e -> updateRRDisplay());
        
        rrPanel.add(rrValueLabel);
        rrPanel.add(Box.createHorizontalStrut(20));
        rrPanel.add(updateRRBtn);
        content.add(rrPanel, gbc);
        
        // 3. SETUP QUALITY
        gbc.gridx = 0; 
        gbc.gridy++;
        JLabel qualityLabel = createStyledLabel("Setup Quality:", 14, true);
        content.add(qualityLabel, gbc);
        
        gbc.gridx = 1;
        String[] qualityOptions = {"A++", "A+", "B", "C"};
        qualityCombo = new JComboBox<>(qualityOptions);
        styleComboBox(qualityCombo);
        qualityCombo.setPreferredSize(new Dimension(120, 35));
        content.add(qualityCombo, gbc);
        
        add(content, BorderLayout.CENTER);
        
        // ===== RR INFO CARD =====
        JPanel rrInfoCard = createDarkPanel();
        rrInfoCard.setLayout(new BorderLayout());
        rrInfoCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel rrInfoTitle = createStyledLabel("[CHART] Risk/Reward Guidelines", 14, true);
        rrInfoTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        rrInfoCard.add(rrInfoTitle, BorderLayout.NORTH);
        
        JPanel guidelinesPanel = createDarkPanel();
        guidelinesPanel.setLayout(new BoxLayout(guidelinesPanel, BoxLayout.Y_AXIS));
        
        JLabel rrRule1 = new JLabel(" RR automatically calculated from Entry, SL, TP");
        rrRule1.setFont(new Font("Arial", Font.PLAIN, 12));
        rrRule1.setForeground(TEXT_GRAY);
        rrRule1.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel rrRule2 = new JLabel(" Minimum RR: 1.5 for acceptable trades");
        rrRule2.setFont(new Font("Arial", Font.PLAIN, 12));
        rrRule2.setForeground(TEXT_GRAY);
        rrRule2.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel rrRule3 = new JLabel(" Recommended: RR >= 2.0 for optimal trades");
        rrRule3.setFont(new Font("Arial", Font.PLAIN, 12));
        rrRule3.setForeground(TEXT_GRAY);
        rrRule3.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel rrRule4 = new JLabel(" A++ Setup: RR >= 3.0 required");
        rrRule4.setFont(new Font("Arial", Font.PLAIN, 12));
        rrRule4.setForeground(TEXT_GRAY);
        rrRule4.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        guidelinesPanel.add(rrRule1);
        guidelinesPanel.add(Box.createVerticalStrut(5));
        guidelinesPanel.add(rrRule2);
        guidelinesPanel.add(Box.createVerticalStrut(5));
        guidelinesPanel.add(rrRule3);
        guidelinesPanel.add(Box.createVerticalStrut(5));
        guidelinesPanel.add(rrRule4);
        
        rrInfoCard.add(guidelinesPanel, BorderLayout.CENTER);
        
        // Auto-Calc Button
        JButton autoCalcBtn = new JButton(" Auto-Calculate from Trade Data");
        stylePrimaryButton(autoCalcBtn);
        autoCalcBtn.addActionListener(e -> calculateFromTradeData());
        
        JPanel buttonPanel = createDarkPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(autoCalcBtn);
        rrInfoCard.add(buttonPanel, BorderLayout.SOUTH);
        
        add(rrInfoCard, BorderLayout.SOUTH);
    }
    
    private void updateRRDisplay() {
        double rr = trade.calculateExpectedRR();
        
        // Farbe und Groesse basierend auf RR Wert
        if (rr >= 3.0) {
            rrValueLabel.setForeground(SUCCESS_GREEN);
            rrValueLabel.setFont(new Font("Arial", Font.BOLD, 24));
            rrValueLabel.setText("* " + String.format("%.2f", rr) + " *");
        } else if (rr >= 2.0) {
            rrValueLabel.setForeground(SUCCESS_GREEN);
            rrValueLabel.setFont(new Font("Arial", Font.BOLD, 22));
            rrValueLabel.setText("[OK] " + String.format("%.2f", rr));
        } else if (rr >= 1.5) {
            rrValueLabel.setForeground(WARNING_YELLOW);
            rrValueLabel.setFont(new Font("Arial", Font.BOLD, 20));
            rrValueLabel.setText("[WARN] " + String.format("%.2f", rr));
        } else {
            rrValueLabel.setForeground(ERROR_RED);
            rrValueLabel.setFont(new Font("Arial", Font.BOLD, 20));
            rrValueLabel.setText("[NO] " + String.format("%.2f", rr));
        }
        
        // RR im Trade speichern
        trade.setExpectedRR(rr);
    }
    
    private void calculateFromTradeData() {
        if (trade.getEntryPrice() == 0 || trade.getStopLoss() == 0 || trade.getTakeProfit() == 0) {
            // Dark Theme fuer Dialog
            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("Panel.background", BLACK_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            
            JOptionPane.showMessageDialog(this,
                "<html><div style='color: white;'>" +
                "<b>Missing trade data!</b><br><br>" +
                "Please enter in Step 5:<br>" +
                "- Entry Price<br>" +
                "- Stop Loss<br>" +
                "- Take Profit</div></html>",
                "Data Missing", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        updateRRDisplay();
        
        double rr = trade.getExpectedRR();
        
        // Qualitaet basierend auf RR vorschlagen
        if (rr >= 3.0) {
            qualityCombo.setSelectedItem("A++");
        } else if (rr >= 2.0) {
            qualityCombo.setSelectedItem("A+");
        } else if (rr >= 1.5) {
            qualityCombo.setSelectedItem("B");
        } else {
            qualityCombo.setSelectedItem("C");
        }
        
        // Warnung bei schlechter RR
        if (rr < 1.5) {
            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("Panel.background", BLACK_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            
            JOptionPane.showMessageDialog(this,
                "<html><div style='color: white;'>" +
                "<b style='color: #e74c3c;'>[WARN] WARNING: Low Risk/Reward!</b><br><br>" +
                "<b>Current RR:</b> " + String.format("%.2f", rr) + "<br>" +
                "<b>Minimum Recommended:</b> RR >= 1.5<br>" +
                "<b>Optimal:</b> RR >= 2.0<br><br>" +
                "Consider adjusting your Stop Loss or Take Profit.</div></html>",
                "Low Risk/Reward", JOptionPane.WARNING_MESSAGE);
        } else if (rr >= 3.0) {
            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("Panel.background", BLACK_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            
            JOptionPane.showMessageDialog(this,
                "<html><div style='color: white;'>" +
                "<b style='color: #2ecc71;'> EXCELLENT Risk/Reward!</b><br><br>" +
                "<b>Current RR:</b> " + String.format("%.2f", rr) + "<br>" +
                "<b>Status:</b> A++ Setup<br><br>" +
                "This is an optimal trading opportunity!</div></html>",
                "Excellent RR", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    public void saveDataToTrade() {
        trade.setPriceAbove618(priceYes.isSelected());
        trade.setSetupQuality((String) qualityCombo.getSelectedItem());
    }
    
    public Trade getUpdatedTrade() {
        saveDataToTrade();
        return trade;
    }
    
    public void refreshRR() {
        updateRRDisplay();
    }
}