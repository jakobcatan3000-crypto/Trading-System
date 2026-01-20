package tradingapp;

import models.Trade;
import steps.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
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
    private final Color DARK_BG = Color.BLACK;
    private final Color DARK_PANEL = new Color(20, 20, 20);
    private final Color DARK_CARD = new Color(30, 30, 30);
    private final Color DARK_BORDER = new Color(50, 50, 50);
    private final Color ACCENT_COLOR = new Color(102, 126, 234);
    private final Color ACCENT_DARK = new Color(82, 106, 214);
    private final Color TEXT_PRIMARY = Color.WHITE;
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);
    private final Color SUCCESS_DARK = new Color(39, 174, 96);

    private static final String[] STEP_NAMES = {
        "Journal Data",
        "Daily Analysis",
        "Setup Identification",
        "Entry Validation",
        "Trade Information",
        "Trade Management",
        "Final Summary"
    };

    public TradingAppFrame() {
        currentTrade = new Trade();

        setTitle("1H Sweep Trading System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 850);
        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.BLACK);

        createMainLayout();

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

            if (i == currentStep) {
                stepPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(SUCCESS_COLOR, 2),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
                ));
            }

            JLabel numberLabel = new JLabel(String.valueOf(i + 1), SwingConstants.CENTER);
            numberLabel.setFont(new Font("Arial", Font.BOLD, 14));
            numberLabel.setForeground(TEXT_PRIMARY);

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

            panel.add(stepPanel);
        }

        return panel;
    }

    // Windows Fix für Buttons: erzwingt BasicButtonUI + Painting
    private void applyBasicButtonUI(JButton b) {
        b.setUI(new BasicButtonUI());
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(true);
    }

    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, DARK_BORDER),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        panel.setBackground(DARK_PANEL);

        prevBtn = new JButton("<- Previous");
        applyBasicButtonUI(prevBtn);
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
        applyBasicButtonUI(nextBtn);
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

        prevBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (prevBtn.isEnabled()) prevBtn.setBackground(new Color(80, 80, 100));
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
        saveCurrentStepData();
        currentStep = step;
        cardLayout.show(cardPanel, "step" + step);

        switch (currentStep) {
            case 3:
                if (step4 != null) step4.refreshRR();
                break;
            case 5:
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
            case 1:
                canProceed = validateStep2();
                if (!canProceed) errorMessage = "Market is choppy - STOP trading!\nReturn to Step 1.";
                break;
            case 2:
                canProceed = validateStep3();
                if (!canProceed) {
                    if (!step3.isSweepSelected()) errorMessage = "Please select a sweep type!";
                    else errorMessage = "Both CISD and FVG must be confirmed!\nValid Trade = 1H Sweep + CISD + FVG";
                }
                break;
        }

        if (!canProceed) {
            showValidationDialog(errorMessage, currentStep == 2 ? "Setup Required" : "Validation Error");
            return;
        }

        if (currentStep < STEP_NAMES.length - 1) showStep(currentStep + 1);
        else finishSession();
    }

    private boolean validateStep2() { return step2 != null && !step2.isChoppy(); }
    private boolean validateStep3() { return step3 != null && step3.commitAndValidateForNext(true); }

    private void saveCurrentStepData() {
        switch (currentStep) {
            case 0: if (step1 != null) currentTrade = step1.getUpdatedTrade(); break;
            case 1: if (step2 != null) currentTrade = step2.getUpdatedTrade(); break;
            case 2: if (step3 != null) currentTrade = step3.getUpdatedTrade(); break;
            case 3: if (step4 != null) { step4.refreshRR(); currentTrade = step4.getUpdatedTrade(); } break;
            case 4: if (step5 != null) currentTrade = step5.getUpdatedTrade(); break;
            case 5: if (step6 != null) currentTrade = step6.getUpdatedTrade(); break;
            case 6: if (step7 != null) currentTrade = step7.getUpdatedTrade(); break;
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
        if (step7 != null) journalFile = step7.saveToJournalFile(false);

        StringBuilder summary = new StringBuilder();
        summary.append("=== TRADING SESSION SUMMARY ===\n\n");
        summary.append("Date: ").append(nz(currentTrade.getDate())).append("\n");
        summary.append("Asset: ").append(nz(currentTrade.getAsset())).append("\n");
        summary.append("Session: ").append(nz(currentTrade.getSession())).append("\n");
        summary.append("Daily Bias: ").append(nz(currentTrade.getDailyBias())).append("\n");
        summary.append("Emotional State: ").append(currentTrade.getEmotionalState()).append("\n");
        String notes = currentTrade.getNotes();
        if (notes != null && !notes.trim().isEmpty()) summary.append("Notes: ").append(notes.trim()).append("\n");
        summary.append("\n");

        summary.append("Entry Price: ").append(currentTrade.getEntryPrice()).append("\n");
        summary.append("Stop Loss: ").append(currentTrade.getStopLoss()).append("\n");
        summary.append("Take Profit: ").append(currentTrade.getTakeProfit()).append("\n");
        summary.append("Position Size: ").append(currentTrade.getPositionSize()).append(" lots\n");
        summary.append("Expected RR: ").append(String.format("%.2f", currentTrade.calculateExpectedRR())).append("\n\n");

        if (journalFile != null) summary.append("Journal saved as: ").append(journalFile.getName()).append("\n");
        else summary.append("Journal file: (not saved)\n");

        UIManager.put("OptionPane.background", Color.BLACK);
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
        UIManager.put("Button.background", ACCENT_COLOR);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.border", BorderFactory.createLineBorder(ACCENT_DARK));

        JOptionPane.showMessageDialog(this, summary.toString(), "Session Complete", JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        setupSystemWideBlackTheme();

        SwingUtilities.invokeLater(() -> {
            TradingAppFrame frame = new TradingAppFrame();
            frame.setVisible(true);
        });
    }

    // ===== SYSTEM-WIDE THEME SETUP =====
    private static void setupSystemWideBlackTheme() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // IMPORTANT (Windows Fix):
            // Windows/System LAF ignoriert haeufig eigene Button-Backgrounds.
            // BasicButtonUI rendert Background/Foreground-Farben zuverlaessig.
            UIManager.put("ButtonUI", "javax.swing.plaf.basic.BasicButtonUI");
            UIManager.put("ToggleButtonUI", "javax.swing.plaf.basic.BasicToggleButtonUI");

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

            UIManager.put("textForeground", TEXT_WHITE);
            UIManager.put("textBackground", BLACK_CARD);

            UIManager.put("Button.background", BLACK_CARD);
            UIManager.put("Button.foreground", TEXT_WHITE);
            UIManager.put("Button.disabledText", TEXT_GRAY);
            UIManager.put("Button.disabledBackground", new Color(40, 40, 40));

            UIManager.put("ComboBox.background", BLACK_CARD);
            UIManager.put("ComboBox.foreground", TEXT_WHITE);
            UIManager.put("ComboBox.selectionBackground", ACCENT_BLUE);
            UIManager.put("ComboBox.selectionForeground", Color.WHITE);
            UIManager.put("ComboBox.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));

            UIManager.put("Panel.background", BLACK_BG);
            UIManager.put("Label.foreground", TEXT_WHITE);

            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);

        } catch (Exception ignored) {}
    }

    private static String nz(String s) {
        return (s == null || s.trim().isEmpty()) ? "-" : s.trim();
    }
}
