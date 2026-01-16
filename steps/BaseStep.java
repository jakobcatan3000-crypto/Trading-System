package steps;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public abstract class BaseStep extends JPanel {
    
    // ===== BLACK THEME FARBEN =====
    // Diese Farben sind in ALLEN Steps gleich
    protected static final Color BLACK_BG = Color.BLACK;
    protected static final Color BLACK_PANEL = new Color(20, 20, 20);
    protected static final Color BLACK_CARD = new Color(30, 30, 30);
    protected static final Color BLACK_BORDER = new Color(50, 50, 50);
    protected static final Color TEXT_WHITE = Color.WHITE;
    protected static final Color TEXT_GRAY = new Color(200, 200, 200);
    protected static final Color ACCENT_BLUE = new Color(102, 126, 234);
    protected static final Color ACCENT_DARK_BLUE = new Color(82, 106, 214);
    protected static final Color SUCCESS_GREEN = new Color(46, 204, 113);
    protected static final Color WARNING_YELLOW = new Color(241, 196, 15);
    protected static final Color ERROR_RED = new Color(231, 76, 60);
    
    // ===== HELPER METHODEN FUeR ALLE STEPS =====
    
    // Erstellt ein Panel mit Titelrahmen
    protected JPanel createStyledPanel(String title) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(BLACK_PANEL);
        
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            title
        );
        border.setTitleFont(new Font("Arial", Font.BOLD, 12));
        border.setTitleColor(TEXT_GRAY);
        panel.setBorder(BorderFactory.createCompoundBorder(
            border,
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        return panel;
    }
    
    // Erstellt ein Panel ohne Titel (nur fuer Layout)
    protected JPanel createDarkPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BLACK_PANEL);
        return panel;
    }
    
    // Stil fuer Textfelder
    protected void styleTextField(JTextField textField) {
        textField.setBackground(BLACK_CARD);
        textField.setForeground(TEXT_WHITE);
        textField.setCaretColor(TEXT_WHITE);
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        textField.setFont(new Font("Arial", Font.PLAIN, 14));
    }
    
    // Stil fuer TextArea (fuer mehrzeiligen Text)
    protected void styleTextArea(JTextArea textArea) {
        textArea.setBackground(BLACK_CARD);
        textArea.setForeground(TEXT_WHITE);
        textArea.setCaretColor(TEXT_WHITE);
        textArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
    }
    
    // Stil fuer ComboBox (Dropdown)
    protected void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setBackground(BLACK_CARD);
        comboBox.setForeground(TEXT_WHITE);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        comboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // Custom Renderer fuer dunkle Items
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, 
                    index, isSelected, cellHasFocus);
                
                if (isSelected) {
                    c.setBackground(ACCENT_BLUE);
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(BLACK_CARD);
                    c.setForeground(TEXT_WHITE);
                }
                
                // Hover-Effekt
                if (index != -1 && !isSelected) {
                    c.setBackground(new Color(40, 40, 50));
                }
                
                return c;
            }
        });
    }
    
    // Stil fuer normale Buttons
    protected void styleButton(JButton button) {
        button.setBackground(BLACK_CARD);
        button.setForeground(TEXT_WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // Hover-Effekt
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(40, 40, 40));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(BLACK_CARD);
            }
        });
    }
    
    // Stil fuer Akzent-Buttons (primaere Aktionen)
    protected void stylePrimaryButton(JButton button) {
        button.setBackground(ACCENT_BLUE);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_DARK_BLUE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Hover-Effekt
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_DARK_BLUE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_BLUE);
            }
        });
    }
    
    // Stil fuer Checkbox
    protected void styleCheckBox(JCheckBox checkBox) {
        checkBox.setBackground(BLACK_BG);
        checkBox.setForeground(TEXT_WHITE);
        checkBox.setFocusPainted(false);
        checkBox.setFont(new Font("Arial", Font.PLAIN, 14));
    }
    
    // Stil fuer RadioButton
    protected void styleRadioButton(JRadioButton radioButton) {
        radioButton.setBackground(BLACK_BG);
        radioButton.setForeground(TEXT_WHITE);
        radioButton.setFocusPainted(false);
        radioButton.setFont(new Font("Arial", Font.PLAIN, 14));
    }
    
    // Stil fuer Slider
    protected void styleSlider(JSlider slider) {
        slider.setBackground(BLACK_BG);
        slider.setForeground(TEXT_WHITE);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setMajorTickSpacing(25);
        slider.setMinorTickSpacing(5);
    }
    
    // Erstellt eine Info-Zeile (fuer Hilfetexte)
    protected void addInfoLine(JPanel panel, String text) {
        JLabel label = new JLabel("- " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(TEXT_GRAY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(3));
    }
    
    // Erstellt eine Sektion mit Titel
    protected JPanel createSection(String title) {
        JPanel section = new JPanel(new BorderLayout());
        section.setBackground(BLACK_BG);
        section.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        section.add(titleLabel, BorderLayout.NORTH);
        return section;
    }
    
    // Erstellt ein Label mit Stil
    protected JLabel createStyledLabel(String text, int fontSize, boolean bold) {
        JLabel label = new JLabel(text);
        int style = bold ? Font.BOLD : Font.PLAIN;
        label.setFont(new Font("Arial", style, fontSize));
        label.setForeground(TEXT_WHITE);
        return label;
    }
    
    // Initialisiert das Panel mit Standard-Black-Theme
    protected void initBlackTheme() {
        setBackground(BLACK_BG);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
}