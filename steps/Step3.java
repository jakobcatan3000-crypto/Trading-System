package steps;

import models.Trade;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Step3 extends BaseStep {

    private final Trade trade;

    private JComboBox<String> sweepCombo;
    private JRadioButton smtBullish, smtBearish;
    private JRadioButton cisdConfirmed, cisdNotConfirmed;
    private JRadioButton fvgConfirmed, fvgNotConfirmed;

    // MULTI SELECT side factors
    private JList<String> sideFactorsList;

    private JRadioButton tradeValidYes, tradeValidNo;

    private JTextField entryTimeField;
    private JButton enterButton;

    private static final String[] SIDE_FACTORS = {
        "None",
        "BOS (Break of Structure)",
        "IFVG (Inversion FVG)",
        "Internal SMT",
        "Turtle Soup",
        "Order Block (OB)",
        "Liquidity Run",
        "Other"
    };

    public Step3(Trade trade) {
        this.trade = trade;
        initUI();
        populateFromTrade();
    }

    private void initUI() {
        // IMPORTANT FIX:
        // Ensure this step uses BorderLayout so add(..., BorderLayout.CENTER) works reliably.
        setLayout(new BorderLayout());
        setBackground(BLACK_BG);

        // ===== MAIN CONTENT PANEL (GridBag) =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BLACK_BG);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // ============================================
        // VALID TRADE REQUIREMENTS BOX
        // ============================================
        JPanel reqBox = new JPanel(new BorderLayout());
        reqBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        reqBox.setBackground(new Color(30, 30, 40));

        JLabel reqTitle = new JLabel(
            "<html><div style='text-align: center;'>" +
            "<b style='font-size: 16px; color: #ffffff;'>VALID TRADE REQUIREMENTS</b><br>" +
            "<span style='color: #667eea; font-size: 13px;'>A++ Setup required for ES Trades</span></div></html>"
        );
        reqBox.add(reqTitle, BorderLayout.CENTER);

        gbc.gridwidth = 2;
        content.add(reqBox, gbc);

        // ============================================
        // 1. SWEEP TYPE SELECTION
        // ============================================
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel sweepLabel = createStyledLabel("Select Sweep Type:", 14, true);
        content.add(sweepLabel, gbc);

        gbc.gridx = 1;
        String[] sweeps = {
            "Select Sweep Type",
            "1H High Sweep (Bearish)",
            "1H Low Sweep (Bullish)",
            "ES Liquidity Sweep"
        };
        sweepCombo = new JComboBox<>(sweeps);
        styleComboBox(sweepCombo);

        sweepCombo.addActionListener(e -> {
            String selected = (String) sweepCombo.getSelectedItem();
            boolean hasSelection = selected != null && !"Select Sweep Type".equals(selected);
        
            // SMT soll IMMER moeglich sein (bei jeder Sweep-Art),
            // aber erst, wenn ueberhaupt ein Sweep ausgewaehlt wurde.
            smtBullish.setEnabled(hasSelection);
            smtBearish.setEnabled(hasSelection);
        
            // Optional: nur wenn gar kein Sweep ausgewaehlt ist, SMT resetten
            if (!hasSelection) {
                smtBullish.setSelected(false);
                smtBearish.setSelected(false);
            }
        });
        
        content.add(sweepCombo, gbc);

        // ============================================
        // 2. SMT DIRECTION
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel smtLabel = createStyledLabel("SMT Direction:", 14, true);
        content.add(smtLabel, gbc);

        gbc.gridx = 1;
        JPanel smtPanel = createDarkPanel();
        smtPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));

        smtBullish = new JRadioButton("Bullish SMT");
        smtBearish = new JRadioButton("Bearish SMT");
        styleRadioButton(smtBullish);
        styleRadioButton(smtBearish);

        ButtonGroup smtGroup = new ButtonGroup();
        smtGroup.add(smtBullish);
        smtGroup.add(smtBearish);

        smtPanel.add(smtBullish);
        smtPanel.add(smtBearish);

        smtBullish.setEnabled(false);
        smtBearish.setEnabled(false);

        content.add(smtPanel, gbc);

        // ============================================
        // 3. CISD CONFIRMATION
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel cisdLabel = createStyledLabel("CISD:", 14, true);
        content.add(cisdLabel, gbc);

        gbc.gridx = 1;
        JPanel cisdPanel = createDarkPanel();
        cisdPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));

        cisdConfirmed = new JRadioButton("[OK] Confirmed");
        cisdNotConfirmed = new JRadioButton("[NO] Not Confirmed");

        styleRadioButton(cisdConfirmed);
        styleRadioButton(cisdNotConfirmed);

        cisdConfirmed.setForeground(SUCCESS_GREEN);
        cisdNotConfirmed.setForeground(ERROR_RED);

        ButtonGroup cisdGroup = new ButtonGroup();
        cisdGroup.add(cisdConfirmed);
        cisdGroup.add(cisdNotConfirmed);

        cisdPanel.add(cisdConfirmed);
        cisdPanel.add(cisdNotConfirmed);

        content.add(cisdPanel, gbc);

        // ============================================
        // 4. FVG CONFIRMATION
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel fvgLabel = createStyledLabel("Fair Value Gap:", 14, true);
        content.add(fvgLabel, gbc);

        gbc.gridx = 1;
        JPanel fvgPanel = createDarkPanel();
        fvgPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));

        fvgConfirmed = new JRadioButton("[OK] Confirmed");
        fvgNotConfirmed = new JRadioButton("[NO] Not Confirmed");

        styleRadioButton(fvgConfirmed);
        styleRadioButton(fvgNotConfirmed);

        fvgConfirmed.setForeground(SUCCESS_GREEN);
        fvgNotConfirmed.setForeground(ERROR_RED);

        ButtonGroup fvgGroup = new ButtonGroup();
        fvgGroup.add(fvgConfirmed);
        fvgGroup.add(fvgNotConfirmed);

        fvgPanel.add(fvgConfirmed);
        fvgPanel.add(fvgNotConfirmed);

        content.add(fvgPanel, gbc);

        // ============================================
        // 5. SIDE FACTORS (MULTI SELECT)
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel sideLabel = createStyledLabel("Side Factors:", 14, true);
        content.add(sideLabel, gbc);

        gbc.gridx = 1;

        sideFactorsList = new JList<>(SIDE_FACTORS);
        sideFactorsList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        sideFactorsList.setVisibleRowCount(6);
        sideFactorsList.setBackground(new Color(25, 25, 25));
        sideFactorsList.setForeground(Color.WHITE);
        sideFactorsList.setFont(new Font("Arial", Font.PLAIN, 13));
        sideFactorsList.setFixedCellHeight(24);
        sideFactorsList.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        // "None" exklusiv behandeln: wenn andere selektiert werden, None abwaehlen.
        sideFactorsList.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            List<String> sel = sideFactorsList.getSelectedValuesList();
            if (sel.contains("None") && sel.size() > 1) {
                sideFactorsList.removeSelectionInterval(0, 0); // Index 0 = "None"
            }
        });

        JScrollPane sideScroll = new JScrollPane(sideFactorsList);
        sideScroll.setPreferredSize(new Dimension(360, 150));
        sideScroll.getViewport().setBackground(new Color(25, 25, 25));
        sideScroll.setBackground(new Color(25, 25, 25));
        sideScroll.setBorder(BorderFactory.createLineBorder(BLACK_BORDER, 1));

        content.add(sideScroll, gbc);

        // ============================================
        // 6. TRADE VALIDATION
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel validLabel = createStyledLabel("Trade Valid?", 14, true);
        content.add(validLabel, gbc);

        gbc.gridx = 1;
        JPanel tradeValidPanel = createDarkPanel();
        tradeValidPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));

        tradeValidYes = new JRadioButton("[OK] YES - Valid Trade");
        tradeValidNo = new JRadioButton("[NO] NO - Invalid Trade");

        styleRadioButton(tradeValidYes);
        styleRadioButton(tradeValidNo);

        tradeValidYes.setForeground(SUCCESS_GREEN);
        tradeValidNo.setForeground(ERROR_RED);

        ButtonGroup tradeValidGroup = new ButtonGroup();
        tradeValidGroup.add(tradeValidYes);
        tradeValidGroup.add(tradeValidNo);

        tradeValidPanel.add(tradeValidYes);
        tradeValidPanel.add(tradeValidNo);

        content.add(tradeValidPanel, gbc);

        // ============================================
        // 7. ENTRY TIME & ENTER BUTTON
        // ============================================
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JPanel entryPanel = createStyledPanel("Entry Execution");
        entryPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JLabel entryTimeLabel = createStyledLabel("Entry Time:", 13, true);

        entryTimeField = new JTextField(10);
        styleTextField(entryTimeField);
        entryTimeField.setEditable(false);
        entryTimeField.setText("--:--:--");

        JButton setTimeButton = new JButton("[TIME] Set Current Time");
        stylePrimaryButton(setTimeButton);
        setTimeButton.setFont(new Font("Arial", Font.PLAIN, 12));
        setTimeButton.addActionListener(e -> {
            String currentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());
            entryTimeField.setText(currentTime);
            entryTimeField.setForeground(SUCCESS_GREEN);
        });

        enterButton = new JButton("[ENTER] ENTER TRADE");
        stylePrimaryButton(enterButton);
        enterButton.setFont(new Font("Arial", Font.BOLD, 14));
        enterButton.addActionListener(e -> enterTrade());

        entryPanel.add(entryTimeLabel);
        entryPanel.add(entryTimeField);
        entryPanel.add(setTimeButton);
        entryPanel.add(Box.createHorizontalStrut(20));
        entryPanel.add(enterButton);

        content.add(entryPanel, gbc);

        // ===== VALIDATION RULES PANEL =====
        JPanel rulesPanel = createDarkPanel();
        rulesPanel.setLayout(new BoxLayout(rulesPanel, BoxLayout.Y_AXIS));
        rulesPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel rulesTitle = createStyledLabel(" Setup Identification Rules:", 14, true);
        rulesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        rulesPanel.add(rulesTitle);
        rulesPanel.add(Box.createVerticalStrut(10));

        addInfoLine(rulesPanel, "1. MUST select a Sweep Type (1H High/Low or ES Liquidity)");
        addInfoLine(rulesPanel, "2. SMT Direction required for ES trades");
        addInfoLine(rulesPanel, "3. BOTH CISD and FVG must be CONFIRMED for valid trade");
        addInfoLine(rulesPanel, "4. Select Side Factors if present (optional)");
        addInfoLine(rulesPanel, "5. Mark trade as VALID only if all criteria are met");
        addInfoLine(rulesPanel, "6. Set entry time and click ENTER TRADE when ready");

        JLabel formulaLabel = new JLabel(
            "<html><div style='text-align: center; color: #2ecc71; font-weight: bold; margin-top: 10px;'>" +
            "VALID TRADE = 1H Sweep + CISD + FVG</div></html>"
        );
        formulaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formulaLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        rulesPanel.add(formulaLabel);

        // FIX: Put everything into a scrollable container so the rules never cover the entry controls.
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(BLACK_BG);
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        content.setAlignmentX(Component.LEFT_ALIGNMENT);
        rulesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(content);
        main.add(Box.createVerticalStrut(15));
        main.add(rulesPanel);

        JScrollPane scrollPane = new JScrollPane(main);
        scrollPane.getViewport().setBackground(BLACK_BG);
        scrollPane.setBackground(BLACK_BG);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void enterTrade() {
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);

        if (!isSweepSelected()) {
            JOptionPane.showMessageDialog(
                this,
                "Please select a Sweep Type first!",
                "Sweep Type Required",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!areEntryCriteriaMet()) {
            JOptionPane.showMessageDialog(
                this,
                "<html><div style='color: white;'>" +
                "<b style='color: #e74c3c;'>SETUP INCOMPLETE!</b><br><br>" +
                "Both CISD and Fair Value Gap must be CONFIRMED.<br>" +
                "Current status:<br>" +
                "- CISD: " + (cisdConfirmed.isSelected()
                    ? "<span style='color: #2ecc71;'>CONFIRMED</span>"
                    : "<span style='color: #e74c3c;'>NOT CONFIRMED</span>") + "<br>" +
                "- FVG: " + (fvgConfirmed.isSelected()
                    ? "<span style='color: #2ecc71;'>CONFIRMED</span>"
                    : "<span style='color: #e74c3c;'>NOT CONFIRMED</span>") +
                "</div></html>",
                "Entry Criteria Not Met",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!tradeValidYes.isSelected()) {
            JOptionPane.showMessageDialog(
                this,
                "Trade must be marked as VALID (YES) to proceed!",
                "Trade Validation Required",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (entryTimeField.getText().isEmpty() || entryTimeField.getText().equals("--:--:--")) {
            JOptionPane.showMessageDialog(
                this,
                "Please set entry time!",
                "Entry Time Required",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        saveDataToTrade();

        JOptionPane.showMessageDialog(
            this,
            "<html><div style='color: white;'>" +
            "<b style='color: #2ecc71; font-size: 16px;'>[OK] TRADE ENTERED SUCCESSFULLY!</b><br><br>" +
            "Your trade has been recorded and is ready for Entry Validation (Step 4).</div></html>",
            "Trade Entered",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public boolean isSweepSelected() {
        return sweepCombo != null && sweepCombo.getSelectedIndex() > 0;
    }

    public boolean areEntryCriteriaMet() {
        return cisdConfirmed != null && fvgConfirmed != null
            && cisdConfirmed.isSelected() && fvgConfirmed.isSelected();
    }

    public boolean commitAndValidateForNext(boolean showDialogs) {
        if (!isSweepSelected()) {
            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Please select a Sweep Type first!",
                    "Sweep Type Required",
                    JOptionPane.WARNING_MESSAGE
                );
            }
            return false;
        }

        if (!areEntryCriteriaMet()) {
            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Both CISD and Fair Value Gap must be CONFIRMED to proceed.",
                    "Entry Criteria Not Met",
                    JOptionPane.ERROR_MESSAGE
                );
            }
            return false;
        }

        if (tradeValidYes == null || !tradeValidYes.isSelected()) {
            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Trade must be marked as VALID (YES) to proceed!",
                    "Trade Validation Required",
                    JOptionPane.WARNING_MESSAGE
                );
            }
            return false;
        }

        if (entryTimeField == null || entryTimeField.getText().trim().isEmpty()
            || entryTimeField.getText().equals("--:--:--")) {
            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Please set entry time!",
                    "Entry Time Required",
                    JOptionPane.WARNING_MESSAGE
                );
            }
            return false;
        }

        saveDataToTrade();
        return true;
    }

    private void saveDataToTrade() {
        trade.setSweepType((String) sweepCombo.getSelectedItem());

        if (smtBullish.isSelected()) trade.setSmtDirection("Bullish");
        else if (smtBearish.isSelected()) trade.setSmtDirection("Bearish");
        else trade.setSmtDirection("");

        trade.setCisdConfirmed(cisdConfirmed.isSelected());
        trade.setFvgConfirmed(fvgConfirmed.isSelected());

        // Multi select -> store as comma separated string
        List<String> selected = sideFactorsList.getSelectedValuesList();
        String sideValue;
        if (selected == null || selected.isEmpty()) {
            sideValue = "None";
        } else if (selected.size() == 1 && "None".equals(selected.get(0))) {
            sideValue = "None";
        } else {
            List<String> filtered = new ArrayList<>(selected);
            filtered.removeIf("None"::equals);
            sideValue = String.join(", ", filtered);
        }
        trade.setSideFactor(sideValue);

        trade.setTradeValid(tradeValidYes.isSelected());
        trade.setEntryTime(entryTimeField.getText());
    }

    private void populateFromTrade() {
        if (trade.getSweepType() != null && !trade.getSweepType().isEmpty()) {
            sweepCombo.setSelectedItem(trade.getSweepType());
        }

        if ("Bullish".equalsIgnoreCase(trade.getSmtDirection())) {
            smtBullish.setSelected(true);
        } else if ("Bearish".equalsIgnoreCase(trade.getSmtDirection())) {
            smtBearish.setSelected(true);
        }

        if (trade.isCisdConfirmed()) cisdConfirmed.setSelected(true);
        else cisdNotConfirmed.setSelected(true);

        if (trade.isFvgConfirmed()) fvgConfirmed.setSelected(true);
        else fvgNotConfirmed.setSelected(true);

        // Restore list selection from comma-separated string
        String sf = trade.getSideFactor();
        if (sf == null || sf.trim().isEmpty() || "None".equalsIgnoreCase(sf.trim())) {
            sideFactorsList.setSelectedIndex(0); // None
        } else {
            String[] parts = sf.split(",");
            List<Integer> idx = new ArrayList<>();
            for (String p : parts) {
                String t = p.trim();
                for (int i = 0; i < SIDE_FACTORS.length; i++) {
                    if (SIDE_FACTORS[i].equalsIgnoreCase(t)) {
                        idx.add(i);
                        break;
                    }
                }
            }
            if (idx.isEmpty()) {
                sideFactorsList.setSelectedIndex(0);
            } else {
                int[] indices = idx.stream().mapToInt(Integer::intValue).toArray();
                sideFactorsList.setSelectedIndices(indices);
            }
        }

        if (trade.isTradeValid()) tradeValidYes.setSelected(true);
        else tradeValidNo.setSelected(true);

        if (trade.getEntryTime() != null && !trade.getEntryTime().isEmpty()) {
            entryTimeField.setText(trade.getEntryTime());
            if (!"--:--:--".equals(trade.getEntryTime())) {
                entryTimeField.setForeground(SUCCESS_GREEN);
            }
        }
    }

    public Trade getUpdatedTrade() {
        saveDataToTrade();
        return trade;
    }
}
