package com.mycompany.schoolmanagementproject.designsupport;

import com.mycompany.schoolmanagementproject.designsupport.GradientPanel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.net.URL;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class HogwartsTheme {

    // --- EYE-FRIENDLY HOGWARTS PALETTE ---
    public static final Color MIDNIGHT_TOP    = new Color(26, 36, 58);
    public static final Color MIDNIGHT_BOTTOM = new Color(14, 20, 34);
    public static final Color INPUT_BG        = new Color(17, 24, 40);
    public static final Color TABLE_ROW_EVEN  = new Color(21, 30, 48);
    public static final Color TABLE_ROW_ODD   = new Color(27, 38, 60);
    public static final Color TABLE_GRID      = new Color(46, 61, 92);

    // Matches the central plum/crimson banner in hogwarts_banner.png
    public static final Color BANNER_START    = new Color(105, 14, 34);
    public static final Color BANNER_END      = new Color(44, 18, 52);

    public static final Color BTN_RED_TOP     = new Color(122, 20, 34);
    public static final Color BTN_RED_BOT     = new Color(72, 10, 18);
    public static final Color BTN_RED_HOVER_T = new Color(150, 28, 44);
    public static final Color BTN_RED_HOVER_B = new Color(96, 15, 25);

    public static final Color BTN_NAVY_TOP    = new Color(34, 47, 74);
    public static final Color BTN_NAVY_BOT    = new Color(19, 27, 44);
    public static final Color BTN_NAVY_HOVER_T= new Color(48, 66, 102);
    public static final Color BTN_NAVY_HOVER_B= new Color(28, 40, 64);

    // Soft Antique Gold & Warm Ivory (no harsh neon contrast)
    public static final Color ANTIQUE_GOLD    = new Color(158, 126, 56);
    public static final Color SOFT_GOLD       = new Color(224, 188, 104);
    public static final Color SOFT_IVORY      = new Color(235, 226, 208);

    public static final Font TITLE_FONT  = new Font("Georgia", Font.BOLD, 16);
    public static final Font HEADER_FONT = new Font("Georgia", Font.BOLD, 13);
    public static final Font BODY_FONT   = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font BOLD_FONT   = new Font("SansSerif", Font.BOLD, 12);

    public static ImageIcon loadScaledIcon(String path, int width, int height) {
        URL url = HogwartsTheme.class.getResource(path);
        if (url == null) {
            System.err.println("Image not found: " + path);
            return null;
        }
        ImageIcon icon = new ImageIcon(url);
        Image scaled = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    // Smooth Gradient Title Banner
    public static JPanel createBannerPanel() {
        GradientPanel panel = new GradientPanel(BANNER_START, BANNER_END, true);
        panel.setBorder(BorderFactory.createLineBorder(ANTIQUE_GOLD, 1));
        return panel;
    }

    // Smooth Gradient Dark Card Panel
    public static JPanel createCardPanel() {
        GradientPanel panel = new GradientPanel(MIDNIGHT_TOP, MIDNIGHT_BOTTOM, false);
        panel.setBorder(BorderFactory.createLineBorder(ANTIQUE_GOLD, 1));
        return panel;
    }

    public static void styleBannerTitle(JLabel titleLabel) {
        if (titleLabel != null) {
            titleLabel.setForeground(SOFT_GOLD);
            titleLabel.setFont(TITLE_FONT);
        }
    }

    public static void styleSidebarButton(JButton btn, boolean isActive) {
        if (isActive) {
            applyGradientButton(btn, BTN_RED_TOP, BTN_RED_BOT, BTN_RED_HOVER_T, BTN_RED_HOVER_B,
                    SOFT_GOLD, SOFT_GOLD, new Font("Georgia", Font.BOLD, 13));
        } else {
            applyGradientButton(btn, BTN_NAVY_TOP, BTN_NAVY_BOT, BTN_NAVY_HOVER_T, BTN_NAVY_HOVER_B,
                    SOFT_IVORY, ANTIQUE_GOLD, new Font("Georgia", Font.BOLD, 13));
        }
    }

    public static void styleActionButton(JButton btn) {
        applyGradientButton(btn, BTN_RED_TOP, BTN_RED_BOT, BTN_RED_HOVER_T, BTN_RED_HOVER_B,
                SOFT_GOLD, ANTIQUE_GOLD, BOLD_FONT);
    }

    private static void applyGradientButton(JButton btn, Color top, Color bot,
            Color hoverTop, Color hoverBot, Color textCol, Color borderCol, Font font) {
        btn.setForeground(textCol);
        btn.setFont(font);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setRolloverEnabled(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(borderCol, 1));

        btn.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                AbstractButton b = (AbstractButton) c;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                boolean hover = b.getModel().isRollover();
                GradientPaint gp = new GradientPaint(
                        0, 0, hover ? hoverTop : top,
                        0, b.getHeight(), hover ? hoverBot : bot);
                g2.setPaint(gp);
                g2.fillRect(0, 0, b.getWidth(), b.getHeight());
                g2.dispose();
                super.paint(g, c);
            }
        });
    }

    // Soft Dark-Slate Table (no blinding white/beige!)
    public static void styleTable(JTable table, JScrollPane scrollPane) {
        table.setBackground(TABLE_ROW_EVEN);
        table.setForeground(SOFT_IVORY);
        table.setFont(BODY_FONT);
        table.setRowHeight(26);
        table.setGridColor(TABLE_GRID);
        table.setSelectionBackground(BTN_RED_TOP);
        table.setSelectionForeground(SOFT_GOLD);

        JTableHeader header = table.getTableHeader();
        header.setBackground(BANNER_START);
        header.setForeground(SOFT_GOLD);
        header.setFont(HEADER_FONT);
        header.setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected,
                    boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? TABLE_ROW_EVEN : TABLE_ROW_ODD);
                    c.setForeground(SOFT_IVORY);
                }
                return c;
            }
        });

        if (scrollPane != null) {
            scrollPane.getViewport().setBackground(MIDNIGHT_BOTTOM);
            scrollPane.setBorder(BorderFactory.createLineBorder(ANTIQUE_GOLD, 1));
        }
    }

    public static void applyComponentTheme(Container container) {
        Border inputBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ANTIQUE_GOLD, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        );

        for (Component comp : container.getComponents()) {
            if (comp instanceof JLabel) {
                JLabel lbl = (JLabel) comp;
                if (lbl.getIcon() == null && !lbl.getForeground().equals(SOFT_GOLD)) {
                    lbl.setForeground(SOFT_IVORY);
                    if (lbl.getFont().getSize() < 14) {
                        lbl.setFont(BOLD_FONT);
                    }
                }
            } else if (comp instanceof JTextField) {
                JTextField tf = (JTextField) comp;
                tf.setBackground(INPUT_BG);
                tf.setForeground(SOFT_IVORY);
                tf.setCaretColor(SOFT_GOLD);
                tf.setFont(BODY_FONT);
                tf.setBorder(inputBorder);
            } else if (comp instanceof JComboBox) {
                JComboBox<?> cb = (JComboBox<?>) comp;
                cb.setBackground(MIDNIGHT_TOP);
                cb.setForeground(SOFT_IVORY);
                cb.setFont(BODY_FONT);
            } else if (comp instanceof JCheckBox) {
                JCheckBox chk = (JCheckBox) comp;
                chk.setOpaque(false);
                chk.setForeground(SOFT_IVORY);
                chk.setFont(BODY_FONT);
            } else if (comp instanceof Container) {
                applyComponentTheme((Container) comp);
            }
        }
    }
}