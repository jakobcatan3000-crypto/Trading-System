package steps;

import models.Trade;
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Step7 extends BaseStep {
    private Trade trade;
    private JTextArea summaryArea;
    private JPanel tradeDataPanel;
    private JPanel journalPanel;
    
    public Step7(Trade trade) {
        this.trade = trade;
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
        
        JLabel title = createStyledLabel("[CHART] FINAL TRADE SUMMARY & JOURNAL", 28, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(SUCCESS_GREEN);
        titlePanel.add(title, BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        
        // ===== MAIN CONTENT =====
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(450);
        splitPane.setDividerSize(3);
        splitPane.setBackground(BLACK_BG);
        splitPane.setBorder(BorderFactory.createLineBorder(BLACK_BORDER, 1));
        
        // Obere Haelfte: Handelsdaten
        tradeDataPanel = createTradeDataPanel();
        
        // Untere Haelfte: Journal & Management
        journalPanel = createJournalPanel();
        
        JScrollPane topScroll = new JScrollPane(tradeDataPanel);
        topScroll.getViewport().setBackground(BLACK_PANEL);
        topScroll.setBorder(null);
        
        JScrollPane bottomScroll = new JScrollPane(journalPanel);
        bottomScroll.getViewport().setBackground(BLACK_PANEL);
        bottomScroll.setBorder(null);
        
        splitPane.setTopComponent(topScroll);
        splitPane.setBottomComponent(bottomScroll);
        
        add(splitPane, BorderLayout.CENTER);
        
        // ===== ACTION BUTTONS =====
        JPanel buttonPanel = createDarkPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, BLACK_BORDER),
            BorderFactory.createEmptyBorder(10, 0, 0, 0)
        ));
        
        JButton refreshBtn = new JButton(" Refresh Summary");
        styleButton(refreshBtn);
        refreshBtn.addActionListener(e -> updateSummary());
        
        JButton saveBtn = new JButton("[SAVE] Save to Journal");
        stylePrimaryButton(saveBtn);
        saveBtn.setBackground(ACCENT_BLUE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.addActionListener(e -> saveToJournalFile(true));
        
        JButton finishBtn = new JButton("[OK] FINISH & CLOSE");
        finishBtn.setBackground(SUCCESS_GREEN);
        finishBtn.setForeground(Color.WHITE);
        finishBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(39, 174, 96), 1),
            BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        finishBtn.setFont(new Font("Arial", Font.BOLD, 16));
        finishBtn.setFocusPainted(false);
        finishBtn.addActionListener(e -> finishSession());
        
        // Hover Effekte
        addHoverEffect(refreshBtn, BLACK_CARD, new Color(60, 60, 70));
        addHoverEffect(saveBtn, ACCENT_BLUE, ACCENT_DARK_BLUE);
        addHoverEffect(finishBtn, SUCCESS_GREEN, new Color(39, 174, 96));
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(finishBtn);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createTradeDataPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 15, 10));
        panel.setBackground(BLACK_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // ===== SECTION 1: BASIC INFO =====
        addSectionTitle(panel, "--- JOURNAL DATA ---");
        addDataRow(panel, "[DATE] Date:", trade.getDate() != null ? trade.getDate() : "--");
        addDataRow(panel, "[DATE] Day:", trade.getDayOfWeek() != null ? trade.getDayOfWeek() : "--");
        addDataRow(panel, " Session:", trade.getSession() != null ? trade.getSession() : "--");
        addDataRow(panel, "[MONEY] Asset:", trade.getAsset() != null ? trade.getAsset() : "--");
        addDataRow(panel, " News Event:", trade.getNewsEvent() != null ? trade.getNewsEvent() : "--");
        addDataRow(panel, " Emotional State:", 
                  trade.getEmotionalState() > 0 ? String.valueOf(trade.getEmotionalState()) : "--");
        
        // ===== SECTION 2: ANALYSIS & SETUP =====
        addSectionTitle(panel, "--- ANALYSIS & SETUP ---");
        addDataRow(panel, "[CHART] Daily Bias:", trade.getDailyBias() != null ? trade.getDailyBias() : "--");
        addDataRow(panel, " Notes:", truncate(trade.getNotes(), 60));
        addDataRow(panel, "[UP] 15min FVG:", trade.getGaps15min() != null ? trade.getGaps15min() : "--");
        addDataRow(panel, "[UP] 1H FVG:", trade.getGaps1H() != null ? trade.getGaps1H() : "--");
        addDataRow(panel, "[TARGET] Sweep Type:", trade.getSweepType() != null ? trade.getSweepType() : "--");
        addDataRow(panel, " SMT Direction:", trade.getSmtDirection() != null ? trade.getSmtDirection() : "--");
        addDataRow(panel, " CISD:", trade.isCisdConfirmed() ? "[OK] Confirmed" : "[NO] Not Confirmed");
        addDataRow(panel, " FVG:", trade.isFvgConfirmed() ? "[OK] Confirmed" : "[NO] Not Confirmed");
        addDataRow(panel, "+ Side Factor:", trade.getSideFactor() != null ? trade.getSideFactor() : "--");
        addDataRow(panel, "[OK] Trade Valid?", trade.isTradeValid() ? "[OK] YES" : "[NO] NO");
        
        // ===== SECTION 3: TRADE EXECUTION =====
        addSectionTitle(panel, "--- TRADE EXECUTION ---");
        addDataRow(panel, " Entry Time:", trade.getEntryTime() != null ? trade.getEntryTime() : "--");
        addDataRow(panel, " Entry Price:", 
                  trade.getEntryPrice() > 0 ? String.format("%.5f", trade.getEntryPrice()) : "--");
        addDataRow(panel, "[STOP] Stop Loss:", 
                  trade.getStopLoss() > 0 ? String.format("%.5f", trade.getStopLoss()) : "--");
        addDataRow(panel, "[TARGET] Take Profit:", 
                  trade.getTakeProfit() > 0 ? String.format("%.5f", trade.getTakeProfit()) : "--");
        
        // Berechne Risk/Reward
        double risk = Math.abs(trade.getEntryPrice() - trade.getStopLoss());
        double reward = Math.abs(trade.getTakeProfit() - trade.getEntryPrice());
        double rr = risk > 0 ? reward / risk : 0;
        
        addDataRow(panel, "[DOWN] Risk Distance:", String.format("%.5f", risk));
        addDataRow(panel, "[UP] Reward Distance:", String.format("%.5f", reward));
        
        JLabel rrLabel = new JLabel(String.format("%.2f", rr));
        updateRRFieldColor(rrLabel, rr);
        panel.add(createStyledLabel(" Risk/Reward:", 11, true));
        panel.add(rrLabel);
        
        addDataRow(panel, "[CHART] Position Size:", String.format("%.2f lots", trade.getPositionSize()));
        addDataRow(panel, "[MONEY] Account Risk:", String.format("%.2f%%", trade.getRiskPercent()));
        addDataRow(panel, " Risk Amount:", String.format("%.2f", trade.calculateRiskAmount()));
        
        // ===== SECTION 4: SETUP QUALITY =====
        addSectionTitle(panel, "--- SETUP QUALITY ---");
        addDataRow(panel, "* Setup Quality:", trade.getSetupQuality() != null ? trade.getSetupQuality() : "--");
        addDataRow(panel, "[CHART] Price above 61.8%:", trade.isPriceAbove618() ? "[OK] Yes" : "[NO] No");
        
        JLabel expectedRRLabel = new JLabel(String.format("%.2f", trade.getExpectedRR()));
        updateRRFieldColor(expectedRRLabel, trade.getExpectedRR());
        panel.add(createStyledLabel("[TARGET] Expected RR:", 11, true));
        panel.add(expectedRRLabel);
        
        return panel;
    }
    
    private JPanel createJournalPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BLACK_PANEL);
        
        // Journal Notes
        JPanel notesPanel = new JPanel(new BorderLayout());
        notesPanel.setBackground(BLACK_PANEL);
        notesPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel notesTitle = createStyledLabel("[NOTE] JOURNAL NOTES", 14, true);
        notesTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        notesPanel.add(notesTitle, BorderLayout.NORTH);
        
        summaryArea = new JTextArea(10, 50);
        styleTextArea(summaryArea);
        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        
        // Berechne Risk/Reward fuer das Template
        double entry = trade.getEntryPrice();
        double sl = trade.getStopLoss();
        double tp = trade.getTakeProfit();
        double risk = Math.abs(entry - sl);
        double reward = Math.abs(tp - entry);
        double rr = risk > 0 ? reward / risk : 0;
        
        // Vorlage fuer Journal
        String template = "=== TRADE JOURNAL ENTRY ===\n\n";
        template += "Date: " + (trade.getDate() != null ? trade.getDate() : "") + "\n";
        template += "Asset: " + (trade.getAsset() != null ? trade.getAsset() : "") + "\n";
        template += "Session: " + (trade.getSession() != null ? trade.getSession() : "") + "\n";
        template += "Daily Bias: " + (trade.getDailyBias() != null ? trade.getDailyBias() : "") + "\n";
        template += "Emotional State (1-10): " + trade.getEmotionalState() + "\n";
        template += "Notes: " + (trade.getNotes() != null ? trade.getNotes().trim() : "") + "\n\n";
        template += "Entry Reason:\n";
        template += "- " + (trade.getSweepType() != null ? trade.getSweepType() : "") + "\n";
        template += "- " + (trade.isCisdConfirmed() ? "CISD Confirmed" : "") + "\n";
        template += "- " + (trade.isFvgConfirmed() ? "FVG Confirmed" : "") + "\n";
        template += "- Side Factor: " + (trade.getSideFactor() != null ? trade.getSideFactor() : "") + "\n\n";
        
        template += "Trade Plan:\n";
        template += "- Entry: " + String.format("%.5f", entry) + "\n";
        template += "- SL: " + String.format("%.5f", sl) + " (-" + String.format("%.5f", risk) + ")\n";
        template += "- TP: " + String.format("%.5f", tp) + " (+" + String.format("%.5f", reward) + ")\n";
        template += "- RR: " + String.format("%.2f", rr) + "\n";
        template += "- Position: " + String.format("%.2f", trade.getPositionSize()) + " lots\n\n";
        
        template += "Management Rules:\n";
        template += "- 2RR -> SL to BE\n";
        template += "- 4RR -> SL to 2RR\n";
        template += "- 6RR -> SL to 4RR\n\n";
        
        template += "Lessons Learned:\n";
        template += "- \n";
        template += "- \n";
        template += "- \n";
        
        summaryArea.setText(template);
        
        JScrollPane notesScroll = new JScrollPane(summaryArea);
        notesScroll.getViewport().setBackground(BLACK_CARD);
        notesScroll.setBorder(null);
        notesPanel.add(notesScroll, BorderLayout.CENTER);
        
        // Management Preview
        JPanel managementPanel = new JPanel(new BorderLayout());
        managementPanel.setBackground(BLACK_PANEL);
        managementPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(SUCCESS_GREEN, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel managementTitle = createStyledLabel("[TARGET] MANAGEMENT LEVELS", 14, true);
        managementTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        managementPanel.add(managementTitle, BorderLayout.NORTH);
        
        JTextArea managementArea = new JTextArea();
        styleTextArea(managementArea);
        managementArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        managementArea.setEditable(false);
        
        // Verwende die bereits berechneten Werte
        String managementText = "Entry: " + String.format("%.5f", entry) + "\n";
        managementText += "Stop Loss: " + String.format("%.5f", sl) + "\n";
        managementText += "Take Profit: " + String.format("%.5f", tp) + "\n";
        managementText += "Break-Even: " + String.format("%.5f", entry) + "\n";
        managementText += "2RR Target: " + String.format("%.5f", entry + (risk * 2)) + "\n";
        managementText += "4RR Target: " + String.format("%.5f", entry + (risk * 4)) + "\n";
        managementText += "6RR Target: " + String.format("%.5f", entry + (risk * 6)) + "\n\n";
        
        managementText += "Management Actions:\n";
        managementText += "1. At 2RR -> Move SL to BE\n";
        managementText += "2. At 4RR -> Move SL to 2RR level\n";
        managementText += "3. At 6RR -> Move SL to 4RR level";
        
        managementArea.setText(managementText);
        
        JScrollPane managementScroll = new JScrollPane(managementArea);
        managementScroll.getViewport().setBackground(BLACK_CARD);
        managementScroll.setBorder(null);
        managementPanel.add(managementScroll, BorderLayout.CENTER);
        
        // Zusammenbauen
        JPanel combinedPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        combinedPanel.setBackground(BLACK_PANEL);
        combinedPanel.add(notesPanel);
        combinedPanel.add(managementPanel);
        
        panel.add(combinedPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addSectionTitle(JPanel panel, String title) {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(ACCENT_BLUE);
        panel.add(label);
        
        JLabel empty = new JLabel("");
        panel.add(empty);
    }
    
    private String truncate(String s, int maxLen) {
        if (s == null) return "--";
        String t = s.trim();
        if (t.isEmpty()) return "--";
        if (t.length() <= maxLen) return t;
        return t.substring(0, Math.max(0, maxLen - 3)) + "...";
    }

    private void addDataRow(JPanel panel, String label, String value) {
        JLabel labelComp = createStyledLabel(label, 11, true);
        
        JLabel valueComp = new JLabel(value != null ? value : "--");
        valueComp.setFont(new Font("Arial", Font.PLAIN, 11));
        valueComp.setForeground(TEXT_WHITE);
        
        // Spezielle Formatierung fuer bestimmte Labels
        if (value != null) {
            if (value.contains("[OK]")) {
                valueComp.setForeground(SUCCESS_GREEN);
                valueComp.setFont(new Font("Arial", Font.BOLD, 11));
            } else if (value.contains("[NO]")) {
                valueComp.setForeground(ERROR_RED);
                valueComp.setFont(new Font("Arial", Font.BOLD, 11));
            }
        }
        
        panel.add(labelComp);
        panel.add(valueComp);
    }
    
    private void updateRRFieldColor(JLabel label, double rr) {
        if (rr >= 3.0) {
            label.setForeground(SUCCESS_GREEN);
            label.setFont(new Font("Arial", Font.BOLD, 12));
        } else if (rr >= 2.0) {
            label.setForeground(new Color(46, 204, 113));
            label.setFont(new Font("Arial", Font.BOLD, 12));
        } else if (rr >= 1.5) {
            label.setForeground(WARNING_YELLOW);
            label.setFont(new Font("Arial", Font.BOLD, 12));
        } else {
            label.setForeground(ERROR_RED);
            label.setFont(new Font("Arial", Font.BOLD, 12));
        }
    }
    
    private void updateSummary() {
        // Entferne alte Panels
        if (tradeDataPanel != null && tradeDataPanel.getParent() != null) {
            tradeDataPanel.getParent().remove(tradeDataPanel);
        }
        if (journalPanel != null && journalPanel.getParent() != null) {
            journalPanel.getParent().remove(journalPanel);
        }
        
        // Erstelle neue Panels mit aktuellen Daten
        tradeDataPanel = createTradeDataPanel();
        journalPanel = createJournalPanel();
        
        // Finde und aktualisiere den SplitPane
        Component[] components = getComponents();
        for (Component comp : components) {
            if (comp instanceof JSplitPane) {
                JSplitPane splitPane = (JSplitPane) comp;
                
                JScrollPane topScroll = new JScrollPane(tradeDataPanel);
                topScroll.getViewport().setBackground(BLACK_PANEL);
                topScroll.setBorder(null);
                
                JScrollPane bottomScroll = new JScrollPane(journalPanel);
                bottomScroll.getViewport().setBackground(BLACK_PANEL);
                bottomScroll.setBorder(null);
                
                splitPane.setTopComponent(topScroll);
                splitPane.setBottomComponent(bottomScroll);
                break;
            }
        }
        
        revalidate();
        repaint();
        
        // Dark Theme Dialog
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
        
        JOptionPane.showMessageDialog(this,
            "<html><div style='color: white;'>" +
            "<b style='color: #2ecc71;'>[OK] Summary refreshed!</b><br><br>" +
            "All trade data has been updated with the latest information.</div></html>",
            "Refresh Complete",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public java.io.File saveToJournalFile(boolean showDialogs) {
        java.io.File outFile = null;
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filename = "Trade_Journal_" + timestamp + ".txt";
            outFile = new java.io.File(filename);

            FileWriter writer = new FileWriter(outFile);

            // Berechne Risk/Reward fuer das Journal
            double entry = trade.getEntryPrice();
            double sl = trade.getStopLoss();
            double tp = trade.getTakeProfit();
            double risk = Math.abs(entry - sl);
            double reward = Math.abs(tp - entry);
            double rr = risk > 0 ? reward / risk : 0;

            // Schreibe alle Trade-Daten
            writer.write("=== 1H SWEEP TRADING JOURNAL ===\n");
            writer.write("Date: " + new SimpleDateFormat("dd.MM.yyyy HH:mm:ss").format(new Date()) + "\n\n");

            writer.write("=== STEP 1: JOURNAL DATA ===\n");
            writer.write("Trade Date: " + safe(trade.getDate()) + "\n");
            writer.write("Day: " + safe(trade.getDayOfWeek()) + "\n");
            writer.write("Session: " + safe(trade.getSession()) + "\n");
            writer.write("Sentiment: " + safe(trade.getSentiment()) + "\n");
            writer.write("Asset: " + safe(trade.getAsset()) + "\n");
            writer.write("News Event: " + safe(trade.getNewsEvent()) + "\n");
            writer.write("Emotional State: " + trade.getEmotionalState() + "/10\n\n");

            writer.write("=== STEP 2: DAILY ANALYSIS ===\n");
            writer.write("BSL: " + safe(trade.getBslStatus()) + "\n");
            writer.write("SSL: " + safe(trade.getSslStatus()) + "\n");
            writer.write("15min Gaps: " + safe(trade.getGaps15min()) + "\n");
            writer.write("1H Gaps: " + safe(trade.getGaps1H()) + "\n");
            writer.write("Daily Bias: " + safe(trade.getDailyBias()) + "\n");
            writer.write("Choppy: " + (trade.isChoppy() ? "YES - STOP" : "NO") + "\n\n");

            writer.write("=== STEP 3: SETUP IDENTIFICATION ===\n");
            writer.write("Sweep Type: " + safe(trade.getSweepType()) + "\n");
            writer.write("SMT Direction: " + safe(trade.getSmtDirection()) + "\n");
            writer.write("CISD Confirmed: " + (trade.isCisdConfirmed() ? "YES" : "NO") + "\n");
            writer.write("FVG Confirmed: " + (trade.isFvgConfirmed() ? "YES" : "NO") + "\n");
            writer.write("Side Factor: " + safe(trade.getSideFactor()) + "\n");
            writer.write("Trade Valid: " + (trade.isTradeValid() ? "YES" : "NO") + "\n");
            writer.write("Entry Time: " + safe(trade.getEntryTime()) + "\n\n");

            writer.write("=== STEP 4: ENTRY VALIDATION ===\n");
            writer.write("Price Above 61.8%: " + (trade.isPriceAbove618() ? "YES" : "NO") + "\n");
            writer.write("Expected RR: " + String.format("%.2f", trade.getExpectedRR()) + "\n");
            writer.write("Setup Quality: " + safe(trade.getSetupQuality()) + "\n\n");

            writer.write("=== STEP 5: TRADE INFORMATION ===\n");
            writer.write("Entry: " + trade.getEntryPrice() + "\n");
            writer.write("Stop Loss: " + trade.getStopLoss() + "\n");
            writer.write("Take Profit: " + trade.getTakeProfit() + "\n");
            writer.write("Profit %: " + String.format("%.2f", trade.getProfitPercent()) + "%\n");
            writer.write("Position Size: " + String.format("%.2f", trade.getPositionSize()) + " lots\n");
            writer.write("Risk Amount: " + String.format("%.2f", trade.calculateRiskAmount()) + "\n");
            writer.write("RR (calc): " + String.format("%.2f", rr) + "\n\n");

            writer.write("=== STEP 6: MANAGEMENT RULES ===\n");
            writer.write("(See checkbox selections in UI)\n\n");

            writer.write("=== NOTES ===\n");
            writer.write(summaryArea.getText() + "\n");

            writer.close();

            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Journal saved: " + outFile.getName(),
                    "Saved", JOptionPane.INFORMATION_MESSAGE);
            }

            return outFile;
        } catch (Exception ex) {
            if (showDialogs) {
                JOptionPane.showMessageDialog(this,
                    "Error saving journal: " + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
            }
            return null;
        }
    }

    
    private void finishSession() {
        // Dark Theme Dialog
        UIManager.put("OptionPane.background", BLACK_CARD);
        UIManager.put("Panel.background", BLACK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);

        int confirm = JOptionPane.showConfirmDialog(this,
            "<html><div style='color: white;'>" +
            "<b>Finish trading session and close application?</b><br><br>" +
            "Data can be saved to a journal file.</div></html>",
            "Confirm Finish",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            // Save first (show dialog)
            saveToJournalFile(true);

            // Close window safely (no System.exit)
            java.awt.Window w = SwingUtilities.getWindowAncestor(this);
            if (w != null) {
                w.dispose();
            }
        }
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
    
    public Trade getUpdatedTrade() {
        return trade;
    }

    private static String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "-" : s.trim();
    }
}
