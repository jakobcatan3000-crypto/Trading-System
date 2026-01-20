package tradingapp;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Setze systemweites Black Theme fuer ALLE Swing-Komponenten
        setupSystemWideBlackTheme();
        
        // Starte die Anwendung im Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                System.out.println("[ENTER] Starte 1H Sweep Trading System...");
                
                TradingAppFrame frame = new TradingAppFrame();
                frame.setVisible(true);
                
                System.out.println("[OK] Trading System erfolgreich gestartet!");
                System.out.println("========================================");
                System.out.println("[TARGET] Theme: Professional Black Mode");
                System.out.println("[CHART] Steps: 7");
                System.out.println(" System: " + System.getProperty("os.name"));
                System.out.println("========================================");
                
            } catch (Exception e) {
                System.err.println("[NO] KRITISCHER FEHLER beim Starten:");
                e.printStackTrace();
                
                // Dark Theme fuer Fehlerdialog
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
            // System Look and Feel fuer native Performance
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Grundlegende Farben fuer Black Theme
            Color BLACK_BG = Color.BLACK;
            Color BLACK_PANEL = new Color(20, 20, 20);
            Color BLACK_CARD = new Color(30, 30, 30);
            Color BLACK_BORDER = new Color(50, 50, 50);
            Color TEXT_WHITE = Color.WHITE;
            Color TEXT_GRAY = new Color(200, 200, 200);
            Color ACCENT_BLUE = new Color(102, 126, 234);
            
            // ===== GRUNDLEGENDE SYSTEMEINSTELLUNGEN =====
            UIManager.put("control", BLACK_BG);
            UIManager.put("info", BLACK_PANEL);
            UIManager.put("nimbusBase", BLACK_BG);
            UIManager.put("nimbusFocus", ACCENT_BLUE);
            UIManager.put("nimbusBorder", BLACK_BORDER);
            
            // ===== TEXT =====
            UIManager.put("text", TEXT_WHITE);
            UIManager.put("textText", TEXT_WHITE);
            UIManager.put("textForeground", TEXT_WHITE);
            UIManager.put("textBackground", BLACK_CARD);
            UIManager.put("textHighlight", ACCENT_BLUE);
            UIManager.put("textHighlightText", Color.WHITE);
            
            // ===== LABEL =====
            UIManager.put("Label.background", BLACK_BG);
            UIManager.put("Label.foreground", TEXT_WHITE);
            UIManager.put("Label.disabledForeground", TEXT_GRAY);
            
            // ===== BUTTONS =====
            UIManager.put("Button.background", BLACK_CARD);
            UIManager.put("Button.foreground", TEXT_WHITE);
            UIManager.put("Button.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));
            UIManager.put("Button.focus", ACCENT_BLUE);
            UIManager.put("Button.disabledText", TEXT_GRAY);
            
            // ===== TEXTFELDER =====
            UIManager.put("TextField.background", BLACK_CARD);
            UIManager.put("TextField.foreground", TEXT_WHITE);
            UIManager.put("TextField.caretForeground", TEXT_WHITE);
            UIManager.put("TextField.selectionBackground", ACCENT_BLUE);
            UIManager.put("TextField.selectionForeground", Color.WHITE);
            UIManager.put("TextField.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));
            
            // ===== TEXTAREAS =====
            UIManager.put("TextArea.background", BLACK_CARD);
            UIManager.put("TextArea.foreground", TEXT_WHITE);
            UIManager.put("TextArea.caretForeground", TEXT_WHITE);
            UIManager.put("TextArea.selectionBackground", ACCENT_BLUE);
            UIManager.put("TextArea.selectionForeground", Color.WHITE);
            UIManager.put("TextArea.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));
            
            // ===== COMBOBOXES =====
            UIManager.put("ComboBox.background", BLACK_CARD);
            UIManager.put("ComboBox.foreground", TEXT_WHITE);
            UIManager.put("ComboBox.selectionBackground", ACCENT_BLUE);
            UIManager.put("ComboBox.selectionForeground", Color.WHITE);
            UIManager.put("ComboBox.border", BorderFactory.createLineBorder(BLACK_BORDER, 1));
            
            // ===== CHECKBOXES =====
            UIManager.put("CheckBox.background", BLACK_BG);
            UIManager.put("CheckBox.foreground", TEXT_WHITE);
            
            // ===== RADIOBUTTONS =====
            UIManager.put("RadioButton.background", BLACK_BG);
            UIManager.put("RadioButton.foreground", TEXT_WHITE);
            
            // ===== PANELS =====
            UIManager.put("Panel.background", BLACK_BG);
            UIManager.put("Panel.foreground", TEXT_WHITE);
            
            // ===== DIALOGE =====
            UIManager.put("OptionPane.background", BLACK_CARD);
            UIManager.put("OptionPane.foreground", TEXT_WHITE);
            UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
            
            // ===== MENUS =====
            UIManager.put("MenuBar.background", BLACK_PANEL);
            UIManager.put("MenuBar.foreground", TEXT_WHITE);
            UIManager.put("Menu.background", BLACK_PANEL);
            UIManager.put("Menu.foreground", TEXT_WHITE);
            UIManager.put("MenuItem.background", BLACK_CARD);
            UIManager.put("MenuItem.foreground", TEXT_WHITE);
            
            System.out.println("[OK] Black Theme erfolgreich konfiguriert!");
            
        } catch (Exception e) {
            System.err.println("[WARN] WARNUNG: Black Theme konnte nicht vollstaendig geladen werden:");
            System.err.println("   Fehler: " + e.getMessage());
            
            // Mindestanpassungen fuer Dark Theme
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
}