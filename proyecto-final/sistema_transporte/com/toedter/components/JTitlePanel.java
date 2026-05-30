/*
 * Decompiled with CFR 0.152.
 */
package com.toedter.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

public class JTitlePanel
extends JPanel {
    private static final long serialVersionUID = 9104873267039717087L;
    protected JPanel northPanel;
    protected JLabel label;

    public JTitlePanel(String string, Icon icon, JComponent jComponent, Border border) {
        this.setLayout(new BorderLayout());
        this.label = new JLabel(string, icon, 10);
        this.label.setForeground(Color.WHITE);
        GradientPanel gradientPanel = new GradientPanel(Color.BLACK);
        gradientPanel.setLayout(new BorderLayout());
        gradientPanel.add((Component)this.label, "West");
        int n = 2;
        if (icon == null) {
            ++n;
        }
        gradientPanel.setBorder(BorderFactory.createEmptyBorder(n, 4, n, 1));
        this.add((Component)gradientPanel, "North");
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BorderLayout());
        jPanel.add((Component)jComponent, "North");
        jPanel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        this.add((Component)jPanel, "Center");
        if (border == null) {
            this.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        } else {
            this.setBorder(BorderFactory.createCompoundBorder(border, BorderFactory.createLineBorder(Color.GRAY)));
        }
    }

    public void setTitle(String string, Icon icon) {
        this.label.setText(string);
        this.label.setIcon(icon);
    }

    private static class GradientPanel
    extends JPanel {
        private static final long serialVersionUID = -6385751027379193053L;

        private GradientPanel(Color color) {
            this.setBackground(color);
        }

        public void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            if (this.isOpaque()) {
                Color color = new Color(165, 201, 215);
                int n = this.getWidth();
                int n2 = this.getHeight();
                Graphics2D graphics2D = (Graphics2D)graphics;
                Paint paint = graphics2D.getPaint();
                graphics2D.setPaint(new GradientPaint(0.0f, 0.0f, this.getBackground(), n, 0.0f, color));
                graphics2D.fillRect(0, 0, n, n2);
                graphics2D.setPaint(paint);
            }
        }
    }
}

