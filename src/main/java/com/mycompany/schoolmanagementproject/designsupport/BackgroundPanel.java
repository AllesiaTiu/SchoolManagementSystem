package com.mycompany.schoolmanagementproject.designsupport;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class BackgroundPanel extends JPanel {

    private Image backgroundImage;

    public BackgroundPanel(String resourcePath) {
        setLayout(null); // Keeps all your exact setBounds() positions working!
        URL imgUrl = getClass().getResource(resourcePath);
        if (imgUrl != null) {
            this.backgroundImage = new ImageIcon(imgUrl).getImage();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        if (backgroundImage != null) {
            // Stretch image smoothly to fit the JFrame
            g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            // Dark midnight overlay so text, tables, and gold borders stand out cleanly
            g2d.setColor(new Color(10, 15, 28, 175));
            g2d.fillRect(0, 0, getWidth(), getHeight());
        } else {
            // Fallback color if image isn't found
            g2d.setColor(new Color(16, 24, 40));
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}