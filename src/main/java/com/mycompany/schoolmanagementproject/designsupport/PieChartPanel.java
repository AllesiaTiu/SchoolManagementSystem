package com.mycompany.schoolmanagementproject.designsupport;

import com.mycompany.schoolmanagementproject.designsupport.HogwartsTheme;
import com.mycompany.schoolmanagementproject.model.StudentReport;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import javax.swing.JPanel;

public class PieChartPanel extends JPanel {

    private int deansCount = 0;
    private int passedCount = 0;
    private int failedCount = 0;
    private int noGradeCount = 0;

    private final Color COLOR_DEANS   = new Color(46, 148, 92);   
    private final Color COLOR_PASSED  = new Color(52, 114, 196);  
    private final Color COLOR_FAILED  = new Color(176, 36, 48);   
    private final Color COLOR_NOGRADE = new Color(209, 158, 46);  

    public PieChartPanel() {
        setOpaque(false);
        setLayout(null);
    }

    public void updateStats(ArrayList<StudentReport> reports) {
        deansCount = 0;
        passedCount = 0;
        failedCount = 0;
        noGradeCount = 0;

        if (reports != null) {
            for (StudentReport r : reports) {
                String status = r.getStatus();
                if (status.equalsIgnoreCase("Dean's Lister")) {
                    deansCount++;
                } else if (status.equalsIgnoreCase("Passed")) {
                    passedCount++;
                } else if (status.toLowerCase().contains("warning") || status.toLowerCase().contains("failed")) {
                    failedCount++;
                } else {
                    noGradeCount++;
                }
            }
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int total = deansCount + passedCount + failedCount + noGradeCount;
        int size = 180;
        int x = (getWidth() - size) / 2;
        int y = 18;

        if (total == 0) {
            g2.setColor(HogwartsTheme.SOFT_IVORY);
            g2.setFont(HogwartsTheme.BOLD_FONT);
            g2.drawString("No student statistics yet.", 45, 110);
            g2.dispose();
            return;
        }

        int[] counts = {deansCount, passedCount, failedCount, noGradeCount};
        Color[] colors = {COLOR_DEANS, COLOR_PASSED, COLOR_FAILED, COLOR_NOGRADE};
        String[] labels = {"Dean's Lister", "Passed", "Warning / Failed", "No Grade"};

        double startAngle = 90;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] == 0) continue;
            double angle = (counts[i] * 360.0) / total;
            g2.setColor(colors[i]);
            g2.fillArc(x, y, size, size, (int) Math.round(startAngle), (int) Math.round(-angle));
            startAngle -= angle;
        }

        // Subtle antique gold outer ring around pie
        g2.setColor(HogwartsTheme.ANTIQUE_GOLD);
        g2.setStroke(new BasicStroke(2f));
        g2.drawOval(x, y, size, size);

        // Total label
        g2.setColor(HogwartsTheme.SOFT_GOLD);
        g2.setFont(new Font("Georgia", Font.BOLD, 13));
        String totalText = "Total Students: " + total;
        int tw = g2.getFontMetrics().stringWidth(totalText);
        g2.drawString(totalText, (getWidth() - tw) / 2, y + size + 28);

        // Legend
        int legendY = y + size + 52;
        g2.setFont(new Font("SansSerif", Font.BOLD, 12));
        for (int i = 0; i < labels.length; i++) {
            g2.setColor(colors[i]);
            g2.fillRoundRect(22, legendY - 11, 14, 14, 4, 4);

            g2.setColor(HogwartsTheme.ANTIQUE_GOLD);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(22, legendY - 11, 14, 14, 4, 4);

            double pct = (counts[i] * 100.0) / total;
            g2.setColor(HogwartsTheme.SOFT_IVORY);
            g2.drawString(String.format("%s: %d (%.0f%%)", labels[i], counts[i], pct), 44, legendY);
            legendY += 28;
        }

        g2.dispose();
    }
}