package org.example;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Centralized design system for the desktop visualizer.
 * Keeping the palette, typography, and reusable component styling in one place
 * makes the UI feel like one product instead of unrelated demo screens.
 */
public final class AppTheme {
    public static final Color BACKGROUND = new Color(11, 18, 32);
    public static final Color SURFACE = new Color(17, 25, 40);
    public static final Color SURFACE_ELEVATED = new Color(30, 41, 59);
    public static final Color SURFACE_MUTED = new Color(241, 245, 249);
    public static final Color BORDER = new Color(51, 65, 85);
    public static final Color TEXT = new Color(226, 232, 240);
    public static final Color TEXT_MUTED = new Color(148, 163, 184);
    public static final Color TEXT_DARK = new Color(15, 23, 42);
    public static final Color PRIMARY = new Color(59, 130, 246);
    public static final Color PRIMARY_DARK = new Color(37, 99, 235);
    public static final Color ACCENT = new Color(34, 211, 238);
    public static final Color SUCCESS = new Color(34, 197, 94);
    public static final Color WARNING = new Color(245, 158, 11);
    public static final Color DANGER = new Color(239, 68, 68);

    private static final Font BASE_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font MONO_FONT = new Font("JetBrains Mono", Font.PLAIN, 12);

    private AppTheme() {
    }

    public static void installLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Swing will keep the default look and feel if the platform one is unavailable.
        }

        UIManager.put("Panel.background", SURFACE);
        UIManager.put("Label.font", BASE_FONT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.font", BOLD_FONT);
        UIManager.put("ComboBox.font", BASE_FONT);
        UIManager.put("TextField.font", BASE_FONT);
        UIManager.put("TextArea.font", BASE_FONT);
        UIManager.put("List.font", MONO_FONT);
        UIManager.put("TabbedPane.font", BOLD_FONT);
        UIManager.put("Slider.background", SURFACE_ELEVATED);
        UIManager.put("ScrollPane.border", BorderFactory.createLineBorder(BORDER));
    }

    public static Font titleFont() {
        return TITLE_FONT;
    }

    public static Font monoFont() {
        return MONO_FONT;
    }

    public static Border cardBorder() {
        return new CompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(16, 16, 16, 16)
        );
    }

    public static Border darkCardBorder() {
        return new CompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(16, 16, 16, 16)
        );
    }

    public static JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(BOLD_FONT);
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    public static void stylePrimaryButton(AbstractButton button) {
        styleButton(button, PRIMARY, Color.WHITE);
    }

    public static void styleButton(AbstractButton button, Color background, Color foreground) {
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(BOLD_FONT);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 12, 9, 12));
    }

    public static void styleTextComponent(JComponent component) {
        component.setBackground(Color.WHITE);
        component.setForeground(TEXT_DARK);
        component.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(7, 9, 7, 9)
        ));
    }

    public static void styleModuleControls(Container root) {
        for (Component component : root.getComponents()) {
            if (component instanceof JPanel panel) {
                panel.setOpaque(true);
                panel.setBackground(SURFACE_MUTED);
                styleModuleControls(panel);
            } else if (component instanceof JLabel label) {
                label.setForeground(TEXT_DARK);
                label.setFont(BOLD_FONT);
            } else if (component instanceof JButton button) {
                if (button.getBackground() == null || button.getBackground().equals(UIManager.getColor("Button.background"))) {
                    stylePrimaryButton(button);
                } else {
                    styleButton(button, button.getBackground(), button.getForeground());
                }
            } else if (component instanceof JTextField textField) {
                styleTextComponent(textField);
            } else if (component instanceof JComboBox<?> comboBox) {
                comboBox.setBackground(Color.WHITE);
                comboBox.setForeground(TEXT_DARK);
                comboBox.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true));
            } else if (component instanceof JSlider slider) {
                slider.setOpaque(false);
            } else if (component instanceof JScrollPane scrollPane) {
                scrollPane.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true));
                Component view = scrollPane.getViewport().getView();
                if (view instanceof JTextArea textArea && Color.WHITE.equals(textArea.getBackground())) {
                    styleTextComponent(textArea);
                }
            }
        }
    }
}
