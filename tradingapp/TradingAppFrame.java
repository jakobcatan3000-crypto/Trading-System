package tradingapp;

import models.Trade;
import steps.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TradingAppFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private int currentStep = 0;

    private JPanel progressContainer;

    private Trade currentTrade;
    private Step1 step1;
    private Step2 step2;
    private Step3 step3;
    private Step4 step4;
    private Step5 step5;
    private Step6 step6;
    private Step7 step7;

    private JButton prevBtn, nextBtn;

    // Farbschema fuer Dark Mode - BLACK VERSION
    private final Color DARK_BG = Color.BLACK;                    // Komplett schwarz
    private final Color DARK_PANEL = new Color(20, 20, 20);      // Sehr dunkelgrau
    private final Color DARK_CARD = new Color(30, 30, 30);       // Dunkelgrau fuer Karten
    private final Color DARK_BORDER = new Color(50, 50, 50);     // Dunkelgrau fuer Rahmen
    private final Color ACCENT_COLOR = new Color(102, 126, 234); // Akzent bleibt blau
    private final Color ACCENT_DARK = new Color(82, 106, 214);   // Dunkleres Akzentblau
    private final Color TEXT_PRIMARY = Color.WHITE;              // Primaerer Text weiss
    private final Color SUCCESS_COLOR = new Color(46, 204, 113); // Erfolgsgruen
    private final Color SUCCESS_DARK = new Color(39, 174, 96);   // Dunkleres Gruen

    // Step Names fuer Progress Bar
    private static final String[] STEP_NAMES = {
        "Journal Data",          // Step 0
        "Daily Analysis",        // Step 1
        "Setup Identification",  // Step 2
        "Entry Validation",      // Step 3
        "Trade Information",     // Step 4
        "Trade Management",      // Step 5
        "Final Summary"          // Step 6
    };

    public TradingAppFrame() {
        currentTrade = new Trade();

        setTitle("1H Sweep Trading System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 850);
        setLocationRelativeTo(null);

        // Black Theme fuer gesamtes Fenster
        getContentPane().setBackground(Color.BLACK);

        createMainLayout();

        // Start mit Step 1
        showStep(0);
    }

    private void createMainLayout() {
        setLayout(new BorderLayout());

        // ===== TOP CONTAINER (Header + Progress) =====
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(DARK_BG);

        JPanel headerPanel = createHeaderPanel();
        top.add(headerPanel, BorderLayout.NORTH);

        progressContainer = new JPanel(new BorderLayout());
        progressContainer.setBackground(DARK_PANEL);
        progressContainer.add(createProgressPanel(), BorderLayout.CENTER);
        top.add(progressContainer, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);

        // ===== CARD PANEL FUeR STEPS =====
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(DARK_BG);

        // Steps initialisieren
        step1 = new Step1(currentTrade);
        step2 = new Step2(currentTrade);
        step3 = new Step3(currentTrade);
        step4 = new Step4(currentTrade);
        step5 = new Step5(currentTrade);
        step6 = new Step6(currentTrade);
        step7 = new Step7(currentTrade);

        cardPanel.add(step1, "step0");
        cardPanel.add(step2, "step1");
        cardPanel.add(step3, "step2");
        cardPanel.add(step4, "step3");
        cardPanel.add(step5, "step4");
        cardPanel.add(step6, "step5");
        cardPanel.add(step7, "step6");

        add(cardPanel, BorderLayout.CENTER);

        // ===== NAVIGATION PANEL =====
        JPanel navPanel = createNavigationPanel();
        add(navPanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ACCENT_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT_DARK),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel title = new JLabel("1H SWEEP TRADING SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

        panel.add(title, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createProgressPanel() {
        JPanel panel = new JPanel(new GridLayout(1, STEP_NAMES.length, 5, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.setBackground(DARK_PANEL);

        for (int i = 0; i < STEP_NAMES.length; i++) {
            JPanel stepPanel = new JPanel(new BorderLayout());
            stepPanel.setBackground(DARK_CARD);
            stepPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_BORDER, 2),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));

            // Farbe basierend auf aktuellem Step
            if (i == currentStep) {
                stepPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(SUCCESS_COLOR, 2),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
                ));
            }

            // Kreis mit Nummer
            JLabel numberLabel = new JLabel(String.valueOf(i + 1), SwingConstants.CENTER);
            numberLabel.setFont(new Font("Arial", Font.BOLD, 14));
            numberLabel.setForeground(TEXT_PRIMARY);

            // Hintergrund basierend auf Status
            if (i == currentStep) {
                numberLabel.setBackground(SUCCESS_COLOR);
                numberLabel.setOpaque(true);
                numberLabel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(SUCCESS_DARK, 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            } else if (i < currentStep) {
                numberLabel.setBackground(new Color(60, 60, 80));
                numberLabel.setOpaque(true);
                numberLabel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(80, 80, 100), 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
                numberLabel.setText("");
                numberLabel.setForeground(SUCCESS_COLOR);
            } else {
                numberLabel.setBackground(new Color(50, 50, 65));
                numberLabel.setOpaque(true);
                numberLabel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(DARK_BORDER, 1),
                    BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
            }

            // Step Name
            JLabel nameLabel = new JLabel(STEP_NAMES[i], SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 11));

            if (i == currentStep) {
                nameLabel.setForeground(Color.WHITE);
                nameLabel.setFont(new Font("Arial", Font.BOLD, 11));
            } else if (i < currentStep) {
                nameLabel.setForeground(new Color(220, 220, 220));
            } else {
                nameLabel.setForeground(new Color(180, 180, 180));
            }

            nameLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

            stepPanel.add(numberLabel, BorderLayout.NORTH);
            stepPanel.add(nameLabel, BorderLayout.CENTER);

            // ===== CLICK TO NAVIGATE (Progress Bar) =====
            final int stepIndex = i;
            stepPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            stepPanel.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    if (stepIndex == currentStep) return;

                    if (canNavigateTo(stepIndex)) {
                        showStep(stepIndex);
                    }
                }
            });

            panel.add(stepPanel);
        }

        return panel;
    }

    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, DARK_BORDER),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        panel.setBackground(DARK_PANEL);

        prevBtn = new JButton("<- Previous");
        prevBtn.setEnabled(false);
        prevBtn.setFont(new Font("Arial", Font.PLAIN, 12));
        prevBtn.setBackground(new Color(60, 60, 80));
        prevBtn.setForeground(TEXT_PRIMARY);
        prevBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(DARK_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        prevBtn.setFocusPainted(false);
        prevBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                previousStep();
            }
        });

        nextBtn = new JButton("Next ->");
        nextBtn.setFont(new Font("Arial", Font.BOLD, 12));
        nextBtn.setBackground(ACCENT_COLOR);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_DARK, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        nextBtn.setFocusPainted(false);
        nextBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nextStep();
            }
        });

        // Hover Effekte fuer Buttons
        prevBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (prevBtn.isEnabled()) {
                    prevBtn.setBackground(new Color(80, 80, 100));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                prevBtn.setBackground(new Color(60, 60, 80));
            }
        });

        nextBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nextBtn.setBackground(ACCENT_DARK);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nextBtn.setBackground(ACCENT_COLOR);
            }
        });

        panel.add(prevBtn);
        panel.add(Box.createHorizontalStrut(10));
        panel.add(nextBtn);

        return panel;
    }

    private void showStep(int step) {
        // Speichere Daten vom aktuellen Step BEVOR wir wechseln
        saveCurrentStepData();

        currentStep = step;

        String stepKey = "step" + step;
        cardLayout.show(cardPanel, stepKey);

        // Spezielle Aktionen fuer bestimmte Steps
        switch (currentStep) {
            case 3: // Step 4 (Entry Validation)
                if (step4 != null) step4.refreshRR();
                break;
            case 5: // Step 6 (Trade Management)
                if (step6 != null) step6.refreshFromTrade();
                break;
        }

        updateUI();
    }

    private void previousStep() {
        if (currentStep > 0) showStep(currentStep - 1);
    }

    private void nextStep() {
        boolean canProceed = true;
        String errorMessage = "";

        switch (currentStep) {
            case 1: // Step 2 (Daily Analysis)
                canProceed = validateStep2();
                if (!canProceed) {
                    errorMessage = "Market is choppy - STOP trading!\nReturn to Step 1.";
                }
                break;

            case 2: // Step 3 (Setup Identification)
                canProceed = validateStep3();
                if (!canProceed) {
                    if (!step3.isSweepSelected()) {
                        errorMessage = "Please select a sweep type!";
                    } else {
                        errorMessage = "Both CISD and FVG must be confirmed!\nValid Trade = 1H Sweep + CISD + FVG";
                    }
                }
                break;
        }

        if (!canProceed) {
            showValidationDialog(errorMessage,
                currentStep == 2 ? "Setup Required" : "Validation Error");
            return;
        }

        if (currentStep < STEP_NAMES.length - 1) {
            showStep(currentStep + 1);
        } else {
            finishSession();
        }
    }

    private boolean validateStep2() {
        return step2 != null && !step2.isChoppy();
    }

    private boolean validateStep3() {
        if (step3 == null) return false;
        return step3.commitAndValidateForNext(true);
    }

    private void saveCurrentStepData() {
        switch (currentStep) {
            case 0:
                if (step1 != null) currentTrade = step1.getUpdatedTrade();
                break;
            case 1:
                if (step2 != null) currentTrade = step2.getUpdatedTrade();
                break;
            case 2:
                if (step3 != null) currentTrade = step3.getUpdatedTrade();
                break;
            case 3:
                if (step4 != null) {
                    step4.refreshRR();
                    currentTrade = step4.getUpdatedTrade();
                }
                break;
            case 4:
                if (step5 != null) currentTrade = step5.getUpdatedTrade();
                break;
            case 5:
                if (step6 != null) currentTrade = step6.getUpdatedTrade();
                break;
            case 6:
                if (step7 != null) currentTrade = step7.getUpdatedTrade();
                break;
        }
    }

    private void updateUI() {
        prevBtn.setEnabled(currentStep > 0);

        if (currentStep == STEP_NAMES.length - 1) {
            nextBtn.setText("Finish");
            nextBtn.setBackground(SUCCESS_COLOR);
            nextBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(SUCCESS_DARK, 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
            ));
        } else {
            nextBtn.setText("Next ->");
            nextBtn.setBackground(ACCENT_COLOR);
            nextBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ACCENT_DARK, 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
            ));
        }

        updateProgressBar();
    }

    private void updateProgressBar() {
        if (progressContainer == null) return;
        progressContainer.removeAll();
        progressContainer.add(createProgressPanel(), BorderLayout.CENTER);
        progressContainer.revalidate();
        progressContainer.repaint();
    }

    // ===== CLICK NAVIGATION RULES =====

    private boolean canNavigateTo(int targetStep) {
        if (targetStep == currentStep) return true;

        // Rueckwaerts immer erlauben
        if (targetStep < currentStep) return true;

        // Vorwaerts: validiere alle Steps, die verlassen werden muessen
        for (int s = currentStep; s < targetStep; s++) {
            if (!isStepValidForForwardJump(s)) return false;
        }
        return true;
    }

    private boolean isStepValidForForwardJump(int stepIndex) {
        switch (stepIndex) {
            case 1: // Step 2 (Daily Analysis)
                if (!validateStep2()) {
                    showValidationDialog(
                        "Market is choppy - STOP trading!\nReturn to Step 1.",
                        "Validation Error"
                    );
                    return false;
                }
                return true;

            case 2: // Step 3 (Setup Identification)
                if (!validateStep3()) {
                    String msg;
                    if (step3 != null && !step3.isSweepSelected()) {
                        msg = "Please select a sweep type!";
                    } else {
                        msg = "Setup incomplete!\nCheck CISD/FVG/Trade Valid/Entry Time.";
                    }
                    showValidationDialog(msg, "Setup Required");
                    return false;
                }
                return true;

            default:
                return true;
        }
    }

    private void showValidationDialog(String message, String title) {
        UIManager.put("OptionPane.background", DARK_CARD);
        UIManager.put("Panel.background", DARK_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);

        JOptionPane optionPane = new JOptionPane(message, JOptionPane.WARNING_MESSAGE);
        JDialog dialog = optionPane.createDialog(this, title);
        dialog.setVisible(true);
    }

    private void finishSession() {
        saveCurrentStepData();

        java.io.File journalFile = null;
        if (step7 != null) {
            journalFile = step7.saveToJournalFile(false);
        }

        StringBuilder summary = new StringBuilder();
        summary.append("=== TRADING SESSION SUMMARY ===\n\n");
        summary.append("Date: ").append(nz(currentTrade.getDate())).append("\n");
        summary.append("Asset: ").append(nz(currentTrade.getAsset())).append("\n");
        summary.append("Session: ").append(nz(currentTrade.getSession())).append("\n");
        summary.append("Daily Bias: ").append(nz(currentTrade.getDailyBias())).append("\n");
        summary.append("Emotional State: ").append(currentTrade.getEmotionalState()).append("\n");
        String notes = currentTrade.getNotes();
        if (notes != null && !notes.trim().isEmpty()) {
            summary.append("Notes: ").append(notes.trim()).append("\n");
        }
        summary.append("\n");

        summary.append("Entry Price: ").append(currentTrade.getEntryPrice()).append("\n");
        summary.append("Stop Loss: ").append(currentTrade.getStopLoss()).append("\n");
        summary.append("Take Profit: ").append(currentTrade.getTakeProfit()).append("\n");
        summary.append("Position Size: ").append(currentTrade.getPositionSize()).append(" lots\n");
        summary.append("Expected RR: ").append(String.format("%.2f", currentTrade.calculateExpectedRR())).append("\n\n");

        if (journalFile != null) {
            summary.append("Journal saved as: ").append(journalFile.getName()).append("\n");
        } else {
            summary.append("Journal file: (not saved)\n");
        }

        UIManager.put("OptionPane.background", Color.BLACK);
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        UIManager.put("Button.background", ACCENT_COLOR);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.border", BorderFactory.createLineBorder(ACCENT_DARK));

        JOptionPane.showMessageDialog(this,
            summary.toString(),
            "Session Complete", JOptionPane.INFORMATION_MESSAGE);

        saveTradeData();

        dispose();
    }

    private void saveTradeData() {
        System.out.println("=== TRADE DATA SAVED ===");
        System.out.println("Date: " + currentTrade.getDate());
        System.out.println("Asset: " + currentTrade.getAsset());
        System.out.println("Entry Price: " + currentTrade.getEntryPrice());
        System.out.println("Position Size: " + currentTrade.getPositionSize());
        System.out.println("Stop Loss: " + currentTrade.getStopLoss());
        System.out.println("Take Profit: " + currentTrade.getTakeProfit());
    }

    // ===== MAIN METHODE =====
    public static void main(String[] args) {
        setupSystemWideBlackTheme();

        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("[ENTER] Starte 1H Sweep Trading System...");

                TradingAppFrame frame = new TradingAppFrame();
                frame.setVisible(true);

                System.out.println("[OK] Trading System erfolgreich gestartet!");
            } catch (Exception e) {
                System.err.println("[NO] KRITISCHER FEHLER beim Starten:");
                e.printStackTrace();

                try {
                    UIManager.put("OptionPane.background", Color.BLACK);
                    UIManager.put("Panel.background", Color.BLACK);
                    UIManager.put("OptionPane.messageForeground", Color.WHITE);
                } catch (Exception ignored) {}

                JOptionPane.showMessageDialog(null,
                    "<html><div style='color: white;'>" +
                    "<b style='color: #e74c3c;'>KRITISCHER FEHLER</b><br><br>" +
                    "Die Anwendung konnte nicht gestartet werden:<br>" +
                    "<code>" + e.getMessage() + "</code><br><br>" +
                    "Bitte ueberpruefen Sie:<br>" +
                    "1. Java-Version (mind. Java 8)<br>" +
                    "2. Verfuegbare Speicherressourcen<br>" +
                    "3. System-Berechtigungen</div></html>",
                    "Startfehler",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    // ===== SYSTEM-WIDE THEME SETUP =====
    private static void setupSystemWideBlackTheme() {
        System.out.println(" Initialisiere Black Theme...");

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            Color BLACK_BG = Color.BLACK;
            Color BLACK_PANEL = new Color(20, 20, 20);
            Color BLACK_CARD = new Color(30, 30, 30);
            Color BLACK_BORDER = new Color(50, 50, 50);
            Color TEXT_WHITE = Color.WHITE;
            Color TEXT_GRAY = new Color(200, 200, 200);
            Color ACCENT_BLUE = new Color(102, 126, 234);

            UIManager.put("control", BLACK_BG);
            UIManager.put("info", BLACK_PANEL);
            UIManager.put("nimbusBase", BLACK_BG);
            UIManager.put("nimbusFocus", ACCENT_BLUE);
            UIManager.put("nimbusBorder", BLACK_BORDER);
            UIManager.put("nimbusLightBackground", BLACK_BG);
            UIManager.put("nimbusSelectionBackground", ACCENT_BLUE);

            UIManager.put("text", TEXT_WHITE);
            UIManager.put("textText", TEXT_WHITE);
            UIManager.put("textForeground", TEXT_WHITE);
            UIManager.put("textBackground", BLACK_CARD);
            UIManager.put("textHighlight", ACCENT_BLUE);
            UIManager.put("textHighlightText", Color.WHITE);
            UIManager.put("textInactiveText", TEXT_GRAY);
            UIManager.put("textActiveText", TEXT_WHITE);

            UIManager.put("Label.background", BLACK_BG);
            UIManager.put("Label.foreground", TEXT_WHITE);
            UIManager.put("Label.disabledForeground", TEXT_GRAY);
            UIManager.put("Label.disabledText", TEXT_GRAY);
            UIManager.put("Label.opaque", Boolean.TRUE);

            UIManager.put("Button.background", BLACK_CARD);
            UIManager.put("Button.foreground", TEXT_WHITE);
            UIManager.put("Button.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));
            UIManager.put("Button.focus", ACCENT_BLUE);
            UIManager.put("Button.select", new Color(40, 40, 50));
            UIManager.put("Button.disabledText", TEXT_GRAY);
            UIManager.put("Button.disabledBackground", new Color(40, 40, 40));
            UIManager.put("Button.shadow", BLACK_BORDER);
            UIManager.put("Button.darkShadow", BLACK_BORDER);
            UIManager.put("Button.light", new Color(80, 80, 90));
            UIManager.put("Button.highlight", new Color(70, 70, 80));

            UIManager.put("TextField.background", BLACK_CARD);
            UIManager.put("TextField.foreground", TEXT_WHITE);
            UIManager.put("TextField.caretForeground", TEXT_WHITE);
            UIManager.put("TextField.caretBlinkRate", 500);
            UIManager.put("TextField.inactiveBackground", BLACK_PANEL);
            UIManager.put("TextField.inactiveForeground", TEXT_GRAY);
            UIManager.put("TextField.selectionBackground", ACCENT_BLUE);
            UIManager.put("TextField.selectionForeground", Color.WHITE);
            UIManager.put("TextField.border", BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLACK_BORDER, 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
            ));

            UIManager.put("TextArea.background", BLACK_CARD);
            UIManager.put("TextArea.foreground", TEXT_WHITE);
            UIManager.put("TextArea.caretForeground", TEXT_WHITE);
            UIManager.put("TextArea.selectionBackground", ACCENT_BLUE);
            UIManager.put("TextArea.selectionForeground", Color.WHITE);
            UIManager.put("TextArea.border", BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BLACK_BORDER, 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)
            ));

            UIManager.put("ComboBox.background", BLACK_CARD);
            UIManager.put("ComboBox.foreground", TEXT_WHITE);
            UIManager.put("ComboBox.selectionBackground", ACCENT_BLUE);
            UIManager.put("ComboBox.selectionForeground", Color.WHITE);
            UIManager.put("ComboBox.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));

            UIManager.put("CheckBox.background", BLACK_BG);
            UIManager.put("CheckBox.foreground", TEXT_WHITE);
            UIManager.put("CheckBox.focus", ACCENT_BLUE);

            UIManager.put("RadioButton.background", BLACK_BG);
            UIManager.put("RadioButton.foreground", TEXT_WHITE);
            UIManager.put("RadioButton.focus", ACCENT_BLUE);

            UIManager.put("Panel.background", BLACK_BG);
            UIManager.put("Panel.foreground", TEXT_WHITE);

            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("OptionPane.foreground", TEXT_WHITE);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            UIManager.put("OptionPane.messageBackground", BLACK_CARD);

            System.out.println("[OK] Black Theme erfolgreich konfiguriert!");

        } catch (Exception e) {
            System.err.println("[WARN] WARNUNG: Black Theme konnte nicht vollstaendig geladen werden:");
            System.err.println("   Fehler: " + e.getMessage());

            try {
                UIManager.put("Panel.background", Color.BLACK);
                UIManager.put("Panel.foreground", Color.WHITE);
                UIManager.put("Label.foreground", Color.WHITE);
                UIManager.put("Button.foreground", Color.WHITE);
                UIManager.put("TextField.foreground", Color.WHITE);
                UIManager.put("TextArea.foreground", Color.WHITE);
            } catch (Exception ignored) {}
        }
    }

    private static String nz(String s) {
        return (s == null || s.trim().isEmpty()) ? "-" : s.trim();
    }
}
