package steps;

import models.Trade;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Step6 extends BaseStep {
    private Trade trade;
    
    // UI Komponenten
    private JCheckBox[] ruleCheckboxes;
    private JTextField entryField, slField, tpField, rrField, currentRRField, finalRRField, timeField;
    private JTextField riskField, rewardField;
    
    public Step6(Trade trade) {
        this.trade = trade;
        this.ruleCheckboxes = new JCheckBox[6];
        initUI();
    }
    
    private void initUI() {
        // Black Theme initialisieren
        initBlackTheme();
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // ===== TITLE PANEL =====
        JPanel titlePanel = createDarkPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel title = createStyledLabel("STEP 6: TRADE MANAGEMENT", 24, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(SUCCESS_GREEN);
        titlePanel.add(title, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        
        // ===== MAIN CONTENT =====
        JPanel mainContent = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContent.setBackground(BLACK_BG);
        
        // === LEFT PANEL: TRADE MANAGEMENT RULES ===
        JPanel leftPanel = createRulesPanel();
        JScrollPane leftScrollPane = new JScrollPane(leftPanel);
        leftScrollPane.setBorder(null);
        leftScrollPane.getViewport().setBackground(BLACK_PANEL);
        
        // === RIGHT PANEL: TRADE INFORMATION & CONTROLS ===
        JPanel rightPanel = createTradeInfoPanel();
        JScrollPane rightScrollPane = new JScrollPane(rightPanel);
        rightScrollPane.setBorder(null);
        rightScrollPane.getViewport().setBackground(BLACK_PANEL);
        
        // Beide Panels zum Haupt-Content hinzufuegen
        mainContent.add(leftScrollPane);
        mainContent.add(rightScrollPane);
        
        // Alles zusammenbauen
        add(mainContent, BorderLayout.CENTER);
        
        // Initiale Werte setzen
        updateTradeFields();
    }
    
    private JPanel createRulesPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BLACK_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel titleLabel = createStyledLabel(" MANAGEMENT RULES", 16, true);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(titleLabel);
        
        // Regel Panels erstellen
        JPanel rule1Panel = createRulePanel(
            "[TARGET] 2RR Reached -> SL to BE",
            "When trade reaches 2x Risk-Reward, move Stop Loss to Break-Even",
            "rule1",
            0
        );
        
        JPanel rule2Panel = createRulePanel(
            "[TARGET] 4RR Reached -> SL to 2RR Level",
            "When trade reaches 4x RR, move SL to previous 2RR level",
            "rule2",
            1
        );
        
        JPanel rule3Panel = createRulePanel(
            "[TARGET] 6RR Reached -> SL to 4RR Level",
            "When trade reaches 6x RR, move SL to previous 4RR level",
            "rule3",
            2
        );
        
        JPanel rule4Panel = createRulePanel(
            "[UP] ES TP Hit -> Close NQ Position",
            "If ES takes profit, close NQ position at current market price",
            "rule4",
            3
        );
        
        JPanel rule5Panel = createRulePanel(
            "[UP] NQ TP Hit -> Close Position",
            "If NQ takes profit, close the entire position",
            "rule5",
            4
        );
        
        JPanel rule6Panel = createRulePanel(
            "[TARGET] Move TP to New Liquidity Level",
            "Adjust Take Profit to nearest liquidity level (High Volume/POC)",
            "rule6",
            5
        );
        
        // Alle Regeln hinzufuegen
        panel.add(rule1Panel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rule2Panel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rule3Panel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rule4Panel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rule5Panel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(rule6Panel);
        
        // Info Text am Ende
        JLabel infoLabel = new JLabel("<html><div style='color: #aaaaaa; font-size: 11px; font-style: italic; margin-top: 15px;'>" +
                                    " Enable rules for automatic trade management<br>" +
                                    " Rules execute when price reaches target levels</div></html>");
        infoLabel.setBorder(BorderFactory.createEmptyBorder(15, 5, 0, 5));
        panel.add(infoLabel);
        
        return panel;
    }
    
    private JPanel createTradeInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BLACK_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Info Box: Daten aus Step 5
        JPanel infoBox = new JPanel(new BorderLayout());
        infoBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(SUCCESS_GREEN, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        infoBox.setBackground(new Color(40, 50, 40));
        
        JLabel infoLabel = new JLabel("<html><div style='color: white;'>" +
                                    "<b> Data automatically imported from Step 5</b><br>" +
                                    "You can manually adjust the values</div></html>");
        infoBox.add(infoLabel, BorderLayout.CENTER);
        
        panel.add(infoBox);
        panel.add(Box.createVerticalStrut(15));
        
        // Current Position Info
        JPanel positionPanel = createStyledPanel("Current Position");
        positionPanel.setLayout(new GridLayout(6, 2, 10, 8));
        
        positionPanel.add(createStyledLabel("Entry Price:", 12, false));
        entryField = new JTextField();
        styleTextField(entryField);
        positionPanel.add(entryField);
        
        positionPanel.add(createStyledLabel("Stop Loss:", 12, false));
        slField = new JTextField();
        styleTextField(slField);
        positionPanel.add(slField);
        
        positionPanel.add(createStyledLabel("Take Profit:", 12, false));
        tpField = new JTextField();
        styleTextField(tpField);
        positionPanel.add(tpField);
        
        positionPanel.add(createStyledLabel("Risk Distance:", 12, false));
        riskField = new JTextField();
        styleTextField(riskField);
        riskField.setEditable(false);
        riskField.setBackground(new Color(40, 40, 50));
        riskField.setForeground(ERROR_RED);
        positionPanel.add(riskField);
        
        positionPanel.add(createStyledLabel("Reward Distance:", 12, false));
        rewardField = new JTextField();
        styleTextField(rewardField);
        rewardField.setEditable(false);
        rewardField.setBackground(new Color(40, 40, 50));
        rewardField.setForeground(SUCCESS_GREEN);
        positionPanel.add(rewardField);
        
        positionPanel.add(createStyledLabel("Risk-Reward (RR):", 12, false));
        rrField = new JTextField();
        styleTextField(rrField);
        rrField.setEditable(false);
        rrField.setBackground(new Color(40, 40, 50));
        rrField.setFont(new Font("Arial", Font.BOLD, 14));
        positionPanel.add(rrField);
        
        panel.add(positionPanel);
        panel.add(Box.createVerticalStrut(15));
        
        // Document Listeners fuer RR-Berechnung
        DocumentListener rrListener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { updateRR(); }
            @Override
            public void removeUpdate(DocumentEvent e) { updateRR(); }
            @Override
            public void changedUpdate(DocumentEvent e) { updateRR(); }
            
            private void updateRR() {
                calculateRR();
            }
        };
        
        entryField.getDocument().addDocumentListener(rrListener);
        slField.getDocument().addDocumentListener(rrListener);
        tpField.getDocument().addDocumentListener(rrListener);
        
        // Calculate SL from Current RR
        JPanel calcPanel = createStyledPanel("SL Calculator");
        calcPanel.setLayout(new BorderLayout(10, 5));
        
        JLabel calcLabel = new JLabel("Current RR / 2 = New SL");
        calcLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        calcLabel.setForeground(TEXT_GRAY);
        
        currentRRField = new JTextField("0.0", 5);
        styleTextField(currentRRField);
        
        JButton calcBtn = new JButton(" Calculate New SL");
        stylePrimaryButton(calcBtn);
        calcBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        calcBtn.addActionListener(e -> calculateNewSL());
        
        JPanel calcInputPanel = createDarkPanel();
        calcInputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        calcInputPanel.add(createStyledLabel("Current RR Level:", 12, false));
        calcInputPanel.add(currentRRField);
        
        JPanel calcButtonPanel = createDarkPanel();
        calcButtonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        calcButtonPanel.add(calcLabel);
        calcButtonPanel.add(Box.createHorizontalStrut(10));
        calcButtonPanel.add(calcBtn);
        
        JPanel calcMainPanel = new JPanel(new BorderLayout());
        calcMainPanel.setBackground(BLACK_PANEL);
        calcMainPanel.add(calcInputPanel, BorderLayout.NORTH);
        calcMainPanel.add(calcButtonPanel, BorderLayout.CENTER);
        calcPanel.add(calcMainPanel, BorderLayout.CENTER);
        
        panel.add(calcPanel);
        panel.add(Box.createVerticalStrut(15));
        
        // Final RR & Trade Time
        JPanel finalPanel = createStyledPanel("Trade Summary");
        finalPanel.setLayout(new GridLayout(3, 2, 10, 8));
        
        finalPanel.add(createStyledLabel("Final RR:", 12, false));
        finalRRField = new JTextField("--");
        styleTextField(finalRRField);
        finalRRField.setEditable(false);
        finalRRField.setBackground(new Color(40, 40, 50));
        finalPanel.add(finalRRField);
        
        finalPanel.add(createStyledLabel("Trade Time:", 12, false));
        timeField = new JTextField("--");
        styleTextField(timeField);
        timeField.setEditable(false);
        timeField.setBackground(new Color(40, 40, 50));
        finalPanel.add(timeField);
        
        finalPanel.add(createStyledLabel("Position Size:", 12, false));
        JTextField posSizeField = new JTextField(String.format("%.2f", trade.getPositionSize()));
        styleTextField(posSizeField);
        posSizeField.setEditable(false);
        posSizeField.setBackground(new Color(40, 40, 50));
        posSizeField.setForeground(SUCCESS_GREEN);
        finalPanel.add(posSizeField);
        
        panel.add(finalPanel);
        panel.add(Box.createVerticalStrut(15));
        
        // Control Buttons
        JPanel controlPanel = createDarkPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        JButton activateBtn = new JButton("[OK] Activate Rules");
        activateBtn.setBackground(SUCCESS_GREEN);
        activateBtn.setForeground(Color.WHITE);
        activateBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        activateBtn.setFont(new Font("Arial", Font.BOLD, 12));
        activateBtn.setFocusPainted(false);
        activateBtn.addActionListener(e -> activateRules());
        
        JButton previewBtn = new JButton(" Preview Changes");
        stylePrimaryButton(previewBtn);
        previewBtn.addActionListener(e -> showPreviewDialog());
        
        JButton resetBtn = new JButton(" Reset to Step 5");
        styleButton(resetBtn);
        resetBtn.addActionListener(e -> resetToStep5());
        
        JButton updateTimeBtn = new JButton(" Set Trade Time");
        styleButton(updateTimeBtn);
        updateTimeBtn.addActionListener(e -> {
            String currentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());
            timeField.setText(currentTime);
            timeField.setForeground(SUCCESS_GREEN);
        });
        
        // Hover Effekte fuer Buttons
        addHoverEffect(activateBtn, SUCCESS_GREEN, new Color(39, 174, 96));
        addHoverEffect(previewBtn, ACCENT_BLUE, ACCENT_DARK_BLUE);
        addHoverEffect(resetBtn, BLACK_CARD, new Color(60, 60, 70));
        addHoverEffect(updateTimeBtn, BLACK_CARD, new Color(60, 60, 70));
        
        controlPanel.add(activateBtn);
        controlPanel.add(previewBtn);
        controlPanel.add(resetBtn);
        controlPanel.add(updateTimeBtn);
        
        panel.add(controlPanel);
        
        return panel;
    }
    
    private JPanel createRulePanel(String title, String description, String ruleId, int index) {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBackground(BLACK_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        
        // Checkbox for enabling rule
        JCheckBox enableCheck = new JCheckBox(title);
        styleCheckBox(enableCheck);
        enableCheck.setFont(new Font("Arial", Font.BOLD, 12));
        enableCheck.setSelected(false); // Default aktiv
        
        ruleCheckboxes[index] = enableCheck;
        
        // Description label
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        descLabel.setForeground(TEXT_GRAY);
        
        // Settings button
        JButton settingsBtn = new JButton("");
        styleButton(settingsBtn);
        settingsBtn.setFont(new Font("Arial", Font.PLAIN, 10));
        settingsBtn.setPreferredSize(new Dimension(30, 25));
        settingsBtn.addActionListener(e -> showRuleSettings(ruleId));
        
        // Add components
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(BLACK_CARD);
        leftPanel.add(enableCheck, BorderLayout.NORTH);
        leftPanel.add(descLabel, BorderLayout.SOUTH);
        
        panel.add(leftPanel, BorderLayout.CENTER);
        panel.add(settingsBtn, BorderLayout.EAST);
        
        return panel;
    }
    
    private void updateTradeFields() {
        // Daten vom Trade-Objekt uebernehmen
        if (trade.getEntryPrice() > 0) {
            entryField.setText(String.format("%.5f", trade.getEntryPrice()));
            entryField.setForeground(SUCCESS_GREEN);
        } else {
            entryField.setText("25612.20");
        }
        
        if (trade.getStopLoss() > 0) {
            slField.setText(String.format("%.5f", trade.getStopLoss()));
            slField.setForeground(ERROR_RED);
        } else {
            slField.setText("25555.70");
        }
        
        if (trade.getTakeProfit() > 0) {
            tpField.setText(String.format("%.5f", trade.getTakeProfit()));
            tpField.setForeground(SUCCESS_GREEN);
        } else {
            tpField.setText("25668.70");
        }
        
        // RR berechnen
        calculateRR();
        
        // Final RR setzen
        double rr = trade.calculateExpectedRR();
        finalRRField.setText(String.format("%.2f", rr));
        updateRRFieldColor(finalRRField, rr);
        
        // Position Size aktualisieren
        updatePositionSizeDisplay();
        
        // Zeit setzen
        String currentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());
        timeField.setText(currentTime);
    }
    
    private void updatePositionSizeDisplay() {
        double positionSize = trade.getPositionSize();
        if (positionSize > 0) {
            // Suche nach dem Position Size Feld
            Component[] components = getComponents();
            for (Component comp : components) {
                if (comp instanceof JPanel) {
                    findPositionField((JPanel) comp, positionSize);
                }
            }
        }
    }
    
    private void findPositionField(Container container, double positionSize) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JTextField) {
                JTextField field = (JTextField) comp;
                if (field.getToolTipText() != null && field.getToolTipText().contains("position")) {
                    field.setText(String.format("%.2f", positionSize));
                    
                    // Farbkodierung basierend auf Position Size
                    if (positionSize > 20) {
                        field.setForeground(WARNING_YELLOW);
                    } else if (positionSize > 10) {
                        field.setForeground(SUCCESS_GREEN);
                    } else {
                        field.setForeground(new Color(100, 200, 255));
                    }
                    return;
                }
            }
            
            if (comp instanceof Container) {
                findPositionField((Container) comp, positionSize);
            }
        }
    }
    
    private void calculateRR() {
        try {
            double entry = Double.parseDouble(entryField.getText());
            double sl = Double.parseDouble(slField.getText());
            double tp = Double.parseDouble(tpField.getText());
            
            double risk = Math.abs(entry - sl);
            double reward = Math.abs(tp - entry);
            
            // Update Risk/Reward Fields
            riskField.setText(String.format("%.5f", risk));
            rewardField.setText(String.format("%.5f", reward));
            
            // RR berechnen und anzeigen
            if (risk > 0) {
                double rrRatio = reward / risk;
                rrField.setText(String.format("%.2f", rrRatio));
                updateRRFieldColor(rrField, rrRatio);
                
                // Final RR aktualisieren
                finalRRField.setText(String.format("%.2f", rrRatio));
                updateRRFieldColor(finalRRField, rrRatio);
            } else {
                rrField.setText("N/A");
                rrField.setForeground(TEXT_GRAY);
                finalRRField.setText("N/A");
                finalRRField.setForeground(TEXT_GRAY);
            }
            
        } catch (NumberFormatException ex) {
            rrField.setText("Invalid");
            rrField.setForeground(ERROR_RED);
            riskField.setText("--");
            rewardField.setText("--");
            finalRRField.setText("--");
        }
    }
    
    private void updateRRFieldColor(JTextField field, double rr) {
        if (rr >= 3.0) {
            field.setForeground(SUCCESS_GREEN);
            field.setFont(new Font("Arial", Font.BOLD, 14));
        } else if (rr >= 2.0) {
            field.setForeground(new Color(46, 204, 113));
            field.setFont(new Font("Arial", Font.BOLD, 13));
        } else if (rr >= 1.5) {
            field.setForeground(WARNING_YELLOW);
            field.setFont(new Font("Arial", Font.BOLD, 13));
        } else {
            field.setForeground(ERROR_RED);
            field.setFont(new Font("Arial", Font.BOLD, 13));
        }
    }
    
    private void calculateNewSL() {
        try {
            double currentRR = Double.parseDouble(currentRRField.getText());
            double entry = Double.parseDouble(entryField.getText());
            double risk = entry - Double.parseDouble(slField.getText());
            double newSL = entry - (risk * (currentRR / 2));
            slField.setText(String.format("%.5f", newSL));
            
            // Dark Theme Dialog
            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("Panel.background", BLACK_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            
            JOptionPane.showMessageDialog(this, 
                "<html><div style='color: white;'>" +
                "<b>New SL calculated:</b><br>" +
                String.format("%.5f", newSL) + "<br><br>" +
                "<b>Old SL:</b> " + String.format("%.5f", Double.parseDouble(slField.getText())) + "<br>" +
                "<b>Difference:</b> " + String.format("%.5f", Double.parseDouble(slField.getText()) - newSL) +
                "</div></html>",
                "SL Update", JOptionPane.INFORMATION_MESSAGE);
            
            // RR neu berechnen
            calculateRR();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Please enter valid numbers in all fields", 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void activateRules() {
        // Save current values to trade
        saveDataToTrade();
        
        // Dark Theme Dialog
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
        
        StringBuilder activeRules = new StringBuilder();
        int activeCount = 0;
        for (int i = 0; i < ruleCheckboxes.length; i++) {
            if (ruleCheckboxes[i].isSelected()) {
                activeRules.append(" ").append(ruleCheckboxes[i].getText()).append("\n");
                activeCount++;
            }
        }
        
        JOptionPane.showMessageDialog(this,
            "<html><div style='color: white;'>" +
            "<b style='color: #2ecc71;'>[OK] All rules have been activated!</b><br><br>" +
            "<b>Active Rules (" + activeCount + "):</b><br>" +
            activeRules.toString() + "<br>" +
            "<b>Trade Parameters:</b><br>" +
            "Entry: " + entryField.getText() + "<br>" +
            "SL: " + slField.getText() + "<br>" +
            "TP: " + tpField.getText() + "<br>" +
            "RR: " + rrField.getText() +
            "</div></html>",
            "Rules Activated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showPreviewDialog() {
        StringBuilder preview = new StringBuilder();
        preview.append("=== TRADE MANAGEMENT PREVIEW ===\n\n");
        preview.append("Trade Parameters:\n");
        
        try {
            double entry = Double.parseDouble(entryField.getText());
            double sl = Double.parseDouble(slField.getText());
            double tp = Double.parseDouble(tpField.getText());
            double risk = Math.abs(entry - sl);
            
            preview.append(String.format("Entry: %.5f\n", entry));
            preview.append(String.format("Stop Loss: %.5f\n", sl));
            preview.append(String.format("Take Profit: %.5f\n", tp));
            preview.append(String.format("Risk: %.5f\n", risk));
            preview.append(String.format("Reward: %.5f\n", Math.abs(tp - entry)));
            preview.append(String.format("RR: %s\n\n", rrField.getText()));
            
            preview.append("Active Rules:\n");
            for (int i = 0; i < ruleCheckboxes.length; i++) {
                if (ruleCheckboxes[i].isSelected()) {
                    preview.append(" ").append(ruleCheckboxes[i].getText()).append("\n");
                }
            }
            
            preview.append("\nCalculated SL/TP Levels:\n");
            preview.append(String.format("Break-Even (BE): %.5f\n", entry));
            preview.append(String.format("2RR Level: %.5f\n", entry + (risk * 2)));
            preview.append(String.format("4RR Level: %.5f\n", entry + (risk * 4)));
            preview.append(String.format("6RR Level: %.5f\n", entry + (risk * 6)));
            
            preview.append("\nManagement Actions:\n");
            preview.append("1. At 2RR -> Move SL to ").append(String.format("%.5f", entry)).append(" (BE)\n");
            preview.append("2. At 4RR -> Move SL to ").append(String.format("%.5f", entry + (risk * 2))).append(" (2RR)\n");
            preview.append("3. At 6RR -> Move SL to ").append(String.format("%.5f", entry + (risk * 4))).append(" (4RR)\n");
            
        } catch (NumberFormatException e) {
            preview.append("Error: Invalid numbers in fields\n");
        }
        
        JTextArea previewArea = new JTextArea(preview.toString());
        previewArea.setEditable(false);
        previewArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        previewArea.setBackground(BLACK_CARD);
        previewArea.setForeground(TEXT_WHITE);
        previewArea.setCaretColor(TEXT_WHITE);
        
        JScrollPane scrollPane = new JScrollPane(previewArea);
        scrollPane.getViewport().setBackground(BLACK_CARD);
        
        JOptionPane optionPane = new JOptionPane(scrollPane, 
            JOptionPane.INFORMATION_MESSAGE);
        JDialog dialog = optionPane.createDialog("Management Preview");
        dialog.setVisible(true);
    }
    
    private void resetToStep5() {
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "<html><div style='color: white;'>" +
            "<b>Reset all values to Step 5 data?</b><br><br>" +
            "This will overwrite any changes you made.<br>" +
            "Entry, SL, and TP will be restored to Step 5 values.</div></html>",
            "Confirm Reset",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Reset to original trade data
            updateTradeFields();
            JOptionPane.showMessageDialog(this,
                "Values reset to Step 5 data.",
                "Reset Complete",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void showRuleSettings(String ruleId) {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
            "Rule Settings: " + ruleId, true);
        dialog.setLayout(new BorderLayout());
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(BLACK_CARD);
        
        JTextArea settingsArea = new JTextArea();
        settingsArea.setBackground(BLACK_CARD);
        settingsArea.setForeground(TEXT_WHITE);
        settingsArea.setCaretColor(TEXT_WHITE);
        settingsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        settingsArea.setText("Configure settings for rule: " + ruleId + "\n\n" +
                           "Advanced configuration options:\n" +
                           "- Auto-execution at target levels\n" +
                           "- Notification settings\n" +
                           "- Partial position closing\n" +
                           "- Trailing stop parameters\n\n" +
                           "More settings available in professional version.");
        settingsArea.setEditable(false);
        
        JButton closeBtn = new JButton("Close");
        stylePrimaryButton(closeBtn);
        closeBtn.addActionListener(e -> dialog.dispose());
        
        dialog.add(new JScrollPane(settingsArea), BorderLayout.CENTER);
        dialog.add(closeBtn, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
    
    private void addHoverEffect(JButton button, Color normalColor, Color hoverColor) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(normalColor);
            }
        });
    }
    
    public void saveDataToTrade() {
        try {
            trade.setEntryPrice(Double.parseDouble(entryField.getText()));
            trade.setStopLoss(Double.parseDouble(slField.getText()));
            trade.setTakeProfit(Double.parseDouble(tpField.getText()));
        } catch (NumberFormatException e) {
            // Keep existing values
        }
    }
    
    public Trade getUpdatedTrade() {
        saveDataToTrade();
        return trade;
    }
    
    // Wird aufgerufen wenn Step6 geladen wird
    public void refreshFromTrade() {
        updateTradeFields();
    }
}