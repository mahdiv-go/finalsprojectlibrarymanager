package com.library.ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;

final class Theme {
    static final Color BACKGROUND = new Color(245, 247, 251);
    static final Color CARD = Color.WHITE;
    static final Color PRIMARY = new Color(67, 56, 202);
    static final Color ACCENT = new Color(14, 165, 233);
    static final Color TEXT = new Color(30, 41, 59);
    static final Color MUTED = new Color(100, 116, 139);
    static final Color LINE = new Color(226, 232, 240);
    static final Color STRIPE = new Color(248, 250, 252);
    static final Color SELECTION = new Color(224, 231, 255);
    static final Color SUCCESS = new Color(22, 128, 61);
    static final Color WARNING = new Color(194, 90, 12);
    static final Color DANGER = new Color(200, 36, 36);

    static final Font TITLE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 24);
    static final Font BOLD_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 13);
    static final Font PLAIN_FONT = new Font(Font.SANS_SERIF, Font.PLAIN, 13);

    private Theme() {
    }

    static Border fieldBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LINE),
                BorderFactory.createEmptyBorder(12, 14, 12, 14));
    }

    static void styleInput(JComponent input) {
        input.setFont(PLAIN_FONT);
        input.setForeground(TEXT);
        input.setBackground(CARD);
    }

    static JPanel gradientPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D canvas = (Graphics2D) graphics.create();
                canvas.setPaint(new GradientPaint(0, 0, PRIMARY, getWidth(), 0, ACCENT));
                canvas.fillRect(0, 0, getWidth(), getHeight());
                canvas.dispose();
            }
        };
    }

    static JButton button(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D canvas = (Graphics2D) graphics.create();
                canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                Color fill = color;
                if (getModel().isPressed()) {
                    fill = color.darker();
                } else if (getModel().isRollover()) {
                    fill = color.brighter();
                }
                canvas.setColor(fill);
                canvas.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                canvas.dispose();
                super.paintComponent(graphics);
            }
        };
        button.setFont(BOLD_FONT);
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setRolloverEnabled(true);
        return button;
    }

    static class RowRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
            setHorizontalAlignment(LEFT);
            if (!isSelected) {
                setBackground(row % 2 == 0 ? CARD : STRIPE);
            }
            boolean isStatus = "Status".equals(table.getColumnName(column));
            setFont(isStatus ? BOLD_FONT : PLAIN_FONT);
            if (isStatus) {
                setForeground("Borrowed".equals(value) ? WARNING : SUCCESS);
            } else {
                setForeground(TEXT);
            }
            return this;
        }
    }
}
