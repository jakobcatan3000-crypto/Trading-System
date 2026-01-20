package steps;

import models.Trade;
import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class Step5 extends BaseStep {
    private JTextField entryField, slField, tpField, profitField, positionField;
    private Trade trade;

    public Step5(Trade trade) {
        this.trade = trade;
        initUI();
    }

    private void initUI() {
        // Black Theme initialisieren
        initBlackTheme();

        // Wichtig: BorderLayout fuer ScrollPane
        setLayout(new BorderLayout());
        setBackground(BLACK_BG);

        // ===== TITLE PANEL =====
        JPanel titlePanel = createDarkPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel title = createStyledLabel("STEP 5: TRADE INFORMATION", 24, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(title, BorderLayout.CENTER);

        // ===== MAIN CONTENT PANEL =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BLACK_BG);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Felder: Entry, SL, TP, Profit (Profit wird automatisch berechnet)
        String[] fields = {"Entry Price:", "Stop Loss (SL):", "Take Profit (TP):", "Profit (%):"};

        for (int i = 0; i < fields.length; i++) {
            // Label
            gbc.gridx = 0;
            gbc.gridy = i;
            JLabel label = createStyledLabel(fields[i], 14, false);
            content.add(label, gbc);

            // Text Field
            gbc.gridx = 1;
            JTextField field = new JTextField(12);
            styleTextField(field);

            // Profit-Feld: read-only, styled
            if (i == 3) {
                field.setEditable(false);
                field.setBackground(new Color(40, 40, 50));
                field.setForeground(WARNING_YELLOW);
                field.setFont(new Font("Arial", Font.BOLD, 14));
                field.setText("0.00%");
            }

            content.add(field, gbc);

            // Button-Spalte: nur fuer Entry/SL/TP gibt es "Paste"
            gbc.gridx = 2;
            if (i < 3) {
                JButton pasteBtn = new JButton(" Paste");
                styleButton(pasteBtn);
                pasteBtn.setFont(new Font("Arial", Font.PLAIN, 11));

                final JTextField targetField = field;
                pasteBtn.addActionListener(e -> pasteFromClipboard(targetField));

                content.add(pasteBtn, gbc);
            } else {
                // Profit-Reihe: kein Button -> Spacer
                content.add(Box.createHorizontalStrut(1), gbc);
            }

            // Speichere Referenzen
            switch (i) {
                case 0: entryField = field; break;
                case 1: slField = field; break;
                case 2: tpField = field; break;
                case 3: profitField = field; break;
            }
        }

        // Position Size Anzeige
        gbc.gridx = 0;
        gbc.gridy = fields.length;
        gbc.gridwidth = 1;
        JLabel positionLabel = createStyledLabel("Position Size (Lots):", 14, false);
        content.add(positionLabel, gbc);

        gbc.gridx = 1;
        positionField = new JTextField(12);
        styleTextField(positionField);
        positionField.setEditable(false);
        positionField.setBackground(new Color(40, 40, 50));
        positionField.setForeground(SUCCESS_GREEN);
        positionField.setFont(new Font("Arial", Font.BOLD, 14));
        positionField.setText("0.00");
        content.add(positionField, gbc);

        // Info-Icon fuer Position Size
        gbc.gridx = 2;
        JButton infoButton = new JButton("i Info");
        styleButton(infoButton);
        infoButton.setFont(new Font("Arial", Font.PLAIN, 10));
        infoButton.addActionListener(e -> showPositionSizeInfo());
        content.add(infoButton, gbc);

        // Document Listener fuer Entry und SL Felder (Position Size)
        DocumentListener positionSizeListener = new DocumentListener() {
            private void update() { updatePositionSize(); }
            @Override public void insertUpdate(DocumentEvent e) { update(); }
            @Override public void removeUpdate(DocumentEvent e) { update(); }
            @Override public void changedUpdate(DocumentEvent e) { update(); }
        };

        if (entryField != null) entryField.getDocument().addDocumentListener(positionSizeListener);
        if (slField != null) slField.getDocument().addDocumentListener(positionSizeListener);

        // Live Profit% berechnen sobald Entry oder TP sich aendern
        DocumentListener profitListener = new DocumentListener() {
            private void update() { calculateProfitPercentage(); }
            @Override public void insertUpdate(DocumentEvent e) { update(); }
            @Override public void removeUpdate(DocumentEvent e) { update(); }
            @Override public void changedUpdate(DocumentEvent e) { update(); }
        };

        if (entryField != null) entryField.getDocument().addDocumentListener(profitListener);
        if (tpField != null) tpField.getDocument().addDocumentListener(profitListener);

        // Optional: Sobald TP oder Entry Fokus verlieren, auch nochmal rechnen (schadet nicht)
        if (tpField != null) {
            tpField.addFocusListener(new FocusAdapter() {
                @Override
                public void focusLost(FocusEvent e) {
                    calculateProfitPercentage();
                }
            });
        }
        if (entryField != null) {
            entryField.addFocusListener(new FocusAdapter() {
                @Override
                public void focusLost(FocusEvent e) {
                    calculateProfitPercentage();
                }
            });
        }

        // Calculate RR Info Panel
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 3;

        JPanel rrPanel = createDarkPanel();
        rrPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        rrPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel rrInfoLabel = new JLabel("[UP] RR wird in Step 4 automatisch berechnet basierend auf Entry, SL und TP");
        rrInfoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        rrInfoLabel.setForeground(TEXT_GRAY);
        rrPanel.add(rrInfoLabel);

        content.add(rrPanel, gbc);

        // ===== TRADE INFO PANEL =====
        JPanel tradeInfoPanel = createDarkPanel();
        tradeInfoPanel.setLayout(new BoxLayout(tradeInfoPanel, BoxLayout.Y_AXIS));
        tradeInfoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel infoTitle = createStyledLabel("[TIP] Trade Information Guidelines:", 14, true);
        infoTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        tradeInfoPanel.add(infoTitle);
        tradeInfoPanel.add(Box.createVerticalStrut(10));

        addInfoLine(tradeInfoPanel, "Entry Price: Current market price for trade entry");
        addInfoLine(tradeInfoPanel, "Stop Loss (SL): Maximum loss you're willing to accept");
        addInfoLine(tradeInfoPanel, "Take Profit (TP): Target price for profit taking");
        addInfoLine(tradeInfoPanel, "Profit %: Automatic calculation based on Entry and TP");
        addInfoLine(tradeInfoPanel, "Position Size: Calculated based on account size and risk %");
        addInfoLine(tradeInfoPanel, "Risk per trade: 1.16% of $160,000 account");

        JLabel autoCalcLabel = new JLabel(
            "<html><div style='color: #667eea; font-style: italic; margin-top: 10px;'>" +
            "Tip: Use Paste buttons to quickly fill prices from clipboard</div></html>"
        );
        autoCalcLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        tradeInfoPanel.add(autoCalcLabel);

        // ==========================================================
        // Scroll-Container: Title + Content + Guidelines
        // ==========================================================
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(BLACK_BG);
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.setAlignmentX(Component.LEFT_ALIGNMENT);
        tradeInfoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(titlePanel);
        main.add(content);
        main.add(Box.createVerticalStrut(15));
        main.add(tradeInfoPanel);

        JScrollPane scrollPane = new JScrollPane(main);
        scrollPane.getViewport().setBackground(BLACK_BG);
        scrollPane.setBackground(BLACK_BG);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void showPositionSizeInfo() {
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);

        JOptionPane.showMessageDialog(this,
            "<html><div style='color: white;'>" +
            "<b>Position Size Calculation:</b><br><br>" +
            "<b>Account Balance:</b> $160,000<br>" +
            "<b>Risk per Trade:</b> 1.16%<br>" +
            "<b>Money at Risk:</b> $1,856<br><br>" +
            "<b>Formula:</b><br>" +
            "Lots = (Account  Risk%) / (Stop Loss Pips  Contract Size)<br><br>" +
            "<b>Example:</b><br>" +
            "Entry: 1.0800, SL: 1.0790<br>" +
            "Stop Loss: 10 pips<br>" +
            "Lots = $1,856 / (10  $10) = 18.56 lots</div></html>",
            "Position Size Information", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pasteFromClipboard(JTextField targetField) {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            if (clipboard.isDataFlavorAvailable(DataFlavor.stringFlavor)) {
                String clipboardText = (String) clipboard.getData(DataFlavor.stringFlavor);
                if (clipboardText != null && !clipboardText.trim().isEmpty()) {
                    String cleanedText = clipboardText.trim()
                        .replace(",", ".")
                        .replaceAll("[^0-9.-]", "");
                    if (!cleanedText.isEmpty()) {
                        targetField.setText(cleanedText);
                        targetField.setForeground(SUCCESS_GREEN);

                        // Position Size aktualisieren
                        if (targetField == entryField || targetField == slField) {
                            updatePositionSize();
                        }

                        // Profit % aktualisieren
                        if (targetField == entryField || targetField == tpField) {
                            calculateProfitPercentage();
                        }
                    }
                }
            }
        } catch (Exception ex) {
            // Ignoriere Fehler
        }
    }

    private void updatePositionSize() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    if (entryField != null && slField != null && positionField != null) {
                        String entryText = entryField.getText().trim();
                        String slText = slField.getText().trim();

                        if (!entryText.isEmpty() && !slText.isEmpty()) {
                            double entry = Double.parseDouble(entryText);
                            double sl = Double.parseDouble(slText);

                            double accountBalance = 160000.0;
                            double riskPercent = 1.16;
                            double contractSize = 1.0;
                            double pipSize = 1.0;

                            double moneyAtRisk = accountBalance * (riskPercent / 100.0);
                            double stopLossPoints = Math.abs(entry - sl);

                            if (stopLossPoints > 0) {
                                double stopLossPips = stopLossPoints / pipSize;
                                double lots = moneyAtRisk / (stopLossPips * contractSize);
                                double roundedLots = Math.round(lots * 100.0) / 100.0;

                                // Farbkodierung basierend auf Lot-Groesse
                                if (roundedLots > 20) {
                                    positionField.setForeground(WARNING_YELLOW);
                                } else if (roundedLots > 10) {
                                    positionField.setForeground(SUCCESS_GREEN);
                                } else {
                                    positionField.setForeground(new Color(100, 200, 255));
                                }

                                positionField.setText(String.format("%.2f", roundedLots));
                                trade.setPositionSize(roundedLots);
                            } else {
                                positionField.setText("0.00");
                            }
                        } else {
                            positionField.setText("0.00");
                        }
                    }
                } catch (NumberFormatException ex) {
                    if (positionField != null) {
                        positionField.setText("0.00");
                    }
                }
            }
        });
    }

    private void calculateProfitPercentage() {
        if (profitField == null) return;

        String entryTxt = (entryField != null) ? entryField.getText().trim() : "";
        String tpTxt = (tpField != null) ? tpField.getText().trim() : "";

        if (!entryTxt.isEmpty() && !tpTxt.isEmpty()) {
            try {
                double entry = Double.parseDouble(entryTxt);
                double tp = Double.parseDouble(tpTxt);

                if (entry == 0) {
                    profitField.setText("0.00%");
                    profitField.setForeground(WARNING_YELLOW);
                    return;
                }

                double profitPercent = ((tp - entry) / entry) * 100.0;

                // Farbkodierung basierend auf Profit %
                if (profitPercent >= 1.0) {
                    profitField.setForeground(SUCCESS_GREEN);
                    profitField.setFont(new Font("Arial", Font.BOLD, 14));
                } else if (profitPercent >= 0.5) {
                    profitField.setForeground(WARNING_YELLOW);
                    profitField.setFont(new Font("Arial", Font.BOLD, 14));
                } else {
                    profitField.setForeground(ERROR_RED);
                    profitField.setFont(new Font("Arial", Font.BOLD, 14));
                }

                profitField.setText(String.format("%.2f%%", profitPercent));
                trade.setProfitPercent(String.format("%.2f%%", profitPercent));
            } catch (NumberFormatException ex) {
                profitField.setText("0.00%");
                profitField.setForeground(WARNING_YELLOW);
            }
        } else {
            profitField.setText("0.00%");
            profitField.setForeground(WARNING_YELLOW);
        }
    }

    public void saveDataToTrade() {
        try {
            if (entryField != null && !entryField.getText().isEmpty()) {
                trade.setEntryPrice(Double.parseDouble(entryField.getText()));
            }
            if (slField != null && !slField.getText().isEmpty()) {
                trade.setStopLoss(Double.parseDouble(slField.getText()));
            }
            if (tpField != null && !tpField.getText().isEmpty()) {
                trade.setTakeProfit(Double.parseDouble(tpField.getText()));
            }
        } catch (NumberFormatException e) {
            // Ignoriere Parsing-Fehler
        }
    }

    public Trade getUpdatedTrade() {
        saveDataToTrade();
        return trade;
    }
}
