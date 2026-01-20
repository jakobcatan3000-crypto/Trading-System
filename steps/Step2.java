package steps;

import models.Trade;
import javax.swing.*;
import java.awt.*;

public class Step2 extends BaseStep {
    private JCheckBox buySideLiquidity, noBuySideLiquidity;
    private JCheckBox sellSideLiquidity, noSellSideLiquidity;
    private JComboBox<String> gaps15minCombo, gaps1HCombo;
    private JComboBox<String> biasCombo;
    private JRadioButton notChoppyBtn, choppyBtn;

    private Trade trade;

    public Step2(Trade trade) {
        this.trade = trade;
        initUI();
    }

    private void initUI() {
        // Black Theme initialisieren
        initBlackTheme();

        // Wichtig: BorderLayout, damit ScrollPane sauber sitzt
        setLayout(new BorderLayout());
        setBackground(BLACK_BG);

        // ===== TITLE PANEL =====
        JPanel titlePanel = createDarkPanel();
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel title = createStyledLabel("STEP 2: DAILY ANALYSIS (Information Only)", 24, true);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(title, BorderLayout.CENTER);

        // ===== MAIN CONTENT PANEL =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BLACK_BG);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1.0;
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Info Box
        JPanel infoBox = new JPanel(new BorderLayout());
        infoBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_BLUE, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        infoBox.setBackground(new Color(30, 30, 40));

        JLabel infoLabel = new JLabel("<html><center><b>This step is for information only - all fields are optional</b><br>" +
                                     "Except: Choppy Price Action Check (Mandatory)</center></html>");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(TEXT_GRAY);
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoBox.add(infoLabel, BorderLayout.CENTER);

        gbc.gridwidth = 2;
        content.add(infoBox, gbc);

        // 1. HTF LIQUIDITY
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.gridx = 0;

        JLabel liquidityLabel = createStyledLabel("HTF Liquidity:", 14, true);
        content.add(liquidityLabel, gbc);

        gbc.gridx = 1;
        JPanel liquidityPanel = createStyledPanel("");
        liquidityPanel.setLayout(new GridLayout(2, 2, 10, 10));
        liquidityPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        buySideLiquidity = new JCheckBox("BSL Present");
        noBuySideLiquidity = new JCheckBox("No BSL");
        sellSideLiquidity = new JCheckBox("SSL Present");
        noSellSideLiquidity = new JCheckBox("No SSL");

        styleCheckBox(buySideLiquidity);
        styleCheckBox(noBuySideLiquidity);
        styleCheckBox(sellSideLiquidity);
        styleCheckBox(noSellSideLiquidity);

        ButtonGroup buyGroup = new ButtonGroup();
        buyGroup.add(buySideLiquidity);
        buyGroup.add(noBuySideLiquidity);

        ButtonGroup sellGroup = new ButtonGroup();
        sellGroup.add(sellSideLiquidity);
        sellGroup.add(noSellSideLiquidity);

        liquidityPanel.add(buySideLiquidity);
        liquidityPanel.add(noBuySideLiquidity);
        liquidityPanel.add(sellSideLiquidity);
        liquidityPanel.add(noSellSideLiquidity);

        content.add(liquidityPanel, gbc);

        // 2. HIGHER TIMEFRAME VALUE GAPS
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel valueGapsLabel = createStyledLabel("HTF FVG:", 14, true);
        content.add(valueGapsLabel, gbc);

        gbc.gridx = 1;
        JPanel valueGapsPanel = createStyledPanel("");
        valueGapsPanel.setLayout(new GridLayout(2, 3, 10, 10));
        valueGapsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel min15Label = createStyledLabel("15min FVG:", 12, true);
        String[] gaps15min = {"None", "Bullish", "Bearish", "Both"};
        gaps15minCombo = new JComboBox<>(gaps15min);
        styleComboBox(gaps15minCombo);

        JLabel hour1Label = createStyledLabel("1H FVG:", 12, true);
        String[] gaps1H = {"None", "Bullish", "Bearish", "Both"};
        gaps1HCombo = new JComboBox<>(gaps1H);
        styleComboBox(gaps1HCombo);

        JLabel placeholder = new JLabel("");
        placeholder.setForeground(TEXT_WHITE);

        // 2x3 Grid: wir fuellen bewusst 5 Felder, die letzte Zelle bleibt leer
        valueGapsPanel.add(min15Label);
        valueGapsPanel.add(gaps15minCombo);
        valueGapsPanel.add(placeholder);
        valueGapsPanel.add(hour1Label);
        valueGapsPanel.add(gaps1HCombo);

        content.add(valueGapsPanel, gbc);

        // 3. DAILY BIAS
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel biasLabel = createStyledLabel("Daily Bias:", 14, true);
        content.add(biasLabel, gbc);

        gbc.gridx = 1;
        String[] biasOptions = {"Bullish", "Bearish", "Neutral", "Not Recognizable"};
        biasCombo = new JComboBox<>(biasOptions);
        styleComboBox(biasCombo);

        JPanel biasPanel = createDarkPanel();
        biasPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        biasPanel.add(biasCombo);
        content.add(biasPanel, gbc);

        // 4. CHOPPY PRICE ACTION CHECK
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel choppyLabel = createStyledLabel("Choppy Price Action Check (Mandatory):", 14, true);
        choppyLabel.setForeground(WARNING_YELLOW);
        content.add(choppyLabel, gbc);

        gbc.gridx = 1;
        JPanel choppyPanel = createStyledPanel("");
        choppyPanel.setLayout(new GridLayout(2, 1, 5, 10));
        choppyPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        ButtonGroup choppyGroup = new ButtonGroup();
        notChoppyBtn = new JRadioButton(" Not Choppy - Continue Trading");
        choppyBtn = new JRadioButton(" Choppy - STOP Trading");

        styleRadioButton(notChoppyBtn);
        styleRadioButton(choppyBtn);

        notChoppyBtn.setForeground(SUCCESS_GREEN);
        choppyBtn.setForeground(ERROR_RED);

        notChoppyBtn.setFont(new Font("Arial", Font.BOLD, 13));
        choppyBtn.setFont(new Font("Arial", Font.BOLD, 13));

        choppyGroup.add(notChoppyBtn);
        choppyGroup.add(choppyBtn);

        notChoppyBtn.setSelected(true);

        choppyPanel.add(notChoppyBtn);
        choppyPanel.add(choppyBtn);

        content.add(choppyPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy++;
        JLabel choppyInfo = new JLabel("<html><i>If market is choppy, return to Step 1 and wait for better conditions</i></html>");
        choppyInfo.setFont(new Font("Arial", Font.ITALIC, 11));
        choppyInfo.setForeground(TEXT_GRAY);
        content.add(choppyInfo, gbc);

        // ===== BOTTOM INFO PANEL (Guidelines) =====
        JPanel bottomPanel = createDarkPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel bottomTitle = createStyledLabel("[CHART] Daily Analysis Guidelines:", 14, true);
        bottomTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottomPanel.add(bottomTitle);
        bottomPanel.add(Box.createVerticalStrut(10));

        addInfoLine(bottomPanel, "Analyze HTF (Higher Time Frame) liquidity levels");
        addInfoLine(bottomPanel, "Check for FVGs (Fair Value Gaps) on 15min and 1H charts");
        addInfoLine(bottomPanel, "Determine daily bias based on market structure");
        addInfoLine(bottomPanel, "MANDATORY: Check for choppy price action - STOP if choppy!");
        addInfoLine(bottomPanel, "Only proceed if market is trending or has clear structure");

        // ==========================================================
        // FIX: Alles (Title + Content + Guidelines) scrollbar machen
        // ==========================================================
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(BLACK_BG);
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        titlePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottomPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(titlePanel);
        main.add(content);
        main.add(Box.createVerticalStrut(15));
        main.add(bottomPanel);

        JScrollPane scrollPane = new JScrollPane(main);
        scrollPane.getViewport().setBackground(BLACK_BG);
        scrollPane.setBackground(BLACK_BG);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        add(scrollPane, BorderLayout.CENTER);
    }

    public void saveDataToTrade() {
        trade.setBslStatus(buySideLiquidity.isSelected() ? "Present" :
                          noBuySideLiquidity.isSelected() ? "None" : "");
        trade.setSslStatus(sellSideLiquidity.isSelected() ? "Present" :
                          noSellSideLiquidity.isSelected() ? "None" : "");
        trade.setGaps15min((String) gaps15minCombo.getSelectedItem());
        trade.setGaps1H((String) gaps1HCombo.getSelectedItem());
        trade.setDailyBias((String) biasCombo.getSelectedItem());
        trade.setChoppy(choppyBtn.isSelected());
    }

    public Trade getUpdatedTrade() {
        saveDataToTrade();
        return trade;
    }

    public boolean isChoppy() {
        return choppyBtn.isSelected();
    }
}
