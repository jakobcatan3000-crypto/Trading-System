package steps;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

public abstract class BaseStep extends JPanel {

    // ===== BLACK THEME FARBEN =====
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

    protected JPanel createDarkPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BLACK_PANEL);
        return panel;
    }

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

    // Stil fuer ComboBox (inkl. Windows-Popup-Fix)
    protected void styleComboBox(final JComboBox<?> combo) {
        combo.setOpaque(true);
        combo.setBackground(BLACK_CARD);
        combo.setForeground(TEXT_WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        combo.setFont(new Font("Arial", Font.PLAIN, 14));

        // IMPORTANT (Windows Fix):
        // Manche System-LAFs ignorieren Background/Foreground am ComboBox-Button/Popup.
        // -> BasicComboBoxUI erzwingt saubere Farben (inkl. Pfeilbutton).
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                BasicArrowButton b = new BasicArrowButton(SwingConstants.SOUTH);
                b.setUI(new BasicButtonUI());
                b.setOpaque(true);
                b.setContentAreaFilled(true);
                b.setFocusPainted(false);
                b.setBackground(BLACK_CARD);
                b.setForeground(TEXT_WHITE);
                b.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));
                return b;
            }
        });

        // Renderer fix: gilt sowohl für "angezeigten Wert" (index == -1) als auch für die DropDown-Liste
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setOpaque(true);

                if (isSelected) {
                    lbl.setBackground(ACCENT_BLUE);
                    lbl.setForeground(Color.WHITE);
                } else {
                    lbl.setBackground(BLACK_CARD);
                    lbl.setForeground(TEXT_WHITE);
                }

                return lbl;
            }
        });

        // Popup-Liste (JList) Farben auf Windows zuverlässig setzen
        combo.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                SwingUtilities.invokeLater(() -> {
                    Object child = combo.getAccessibleContext().getAccessibleChild(0);
                    if (child instanceof JPopupMenu) {
                        JPopupMenu popup = (JPopupMenu) child;
                        if (popup.getComponentCount() > 0 && popup.getComponent(0) instanceof JScrollPane) {
                            JScrollPane sp = (JScrollPane) popup.getComponent(0);
                            JViewport vp = sp.getViewport();
                            if (vp != null && vp.getView() instanceof JList) {
                                JList<?> list = (JList<?>) vp.getView();
                                list.setBackground(BLACK_CARD);
                                list.setForeground(TEXT_WHITE);
                                list.setSelectionBackground(ACCENT_BLUE);
                                list.setSelectionForeground(Color.WHITE);
                            }
                        }
                    }
                });
            }
            @Override public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {}
            @Override public void popupMenuCanceled(PopupMenuEvent e) {}
        });

        // falls Combo editierbar ist, Editor-Farben setzen
        if (combo.isEditable() && combo.getEditor() != null && combo.getEditor().getEditorComponent() != null) {
            Component ec = combo.getEditor().getEditorComponent();
            ec.setBackground(BLACK_CARD);
            ec.setForeground(TEXT_WHITE);
        }
    }

    // Stil fuer normale Buttons
    protected void styleButton(JButton button) {
        applyBasicButtonUI(button);

        button.setBackground(BLACK_CARD);
        button.setForeground(TEXT_WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BLACK_BORDER, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.PLAIN, 12));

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
        applyBasicButtonUI(button);

        button.setBackground(ACCENT_BLUE);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_DARK_BLUE, 1),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_DARK_BLUE);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_BLUE);
            }
        });
    }

    // Windows Fix: Erzwingt BasicButtonUI + Opaque, sonst ignoriert Windows-LAF oft Background
    protected void applyBasicButtonUI(AbstractButton button) {
        try {
            button.setUI(new BasicButtonUI());
        } catch (Exception ignored) {}

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(true);
        button.setFocusPainted(false);
    }

    protected void styleCheckBox(JCheckBox checkBox) {
        checkBox.setBackground(BLACK_BG);
        checkBox.setForeground(TEXT_WHITE);
        checkBox.setFocusPainted(false);
        checkBox.setFont(new Font("Arial", Font.PLAIN, 14));
    }

    protected void styleRadioButton(JRadioButton radioButton) {
        radioButton.setBackground(BLACK_BG);
        radioButton.setForeground(TEXT_WHITE);
        radioButton.setFocusPainted(false);
        radioButton.setFont(new Font("Arial", Font.PLAIN, 14));
    }

    protected void styleSlider(JSlider slider) {
        slider.setBackground(BLACK_BG);
        slider.setForeground(TEXT_WHITE);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setMajorTickSpacing(25);
        slider.setMinorTickSpacing(5);
    }

    protected void addInfoLine(JPanel panel, String text) {
        JLabel label = new JLabel("- " + text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(TEXT_GRAY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(3));
    }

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

    protected JLabel createStyledLabel(String text, int fontSize, boolean bold) {
        JLabel label = new JLabel(text);
        int style = bold ? Font.BOLD : Font.PLAIN;
        label.setFont(new Font("Arial", style, fontSize));
        label.setForeground(TEXT_WHITE);
        return label;
    }

    protected void initBlackTheme() {
        setBackground(BLACK_BG);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
}
