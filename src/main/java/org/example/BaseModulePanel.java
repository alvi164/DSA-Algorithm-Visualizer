package org.example;

import javax.swing.*;
import java.awt.*;

public abstract class BaseModulePanel extends JPanel {
    protected JPanel controlPanel;
    protected JPanel canvasPanel;
    protected JSlider speedSlider;
    private JPanel canvasCard;

    public BaseModulePanel() {
        setLayout(new BorderLayout());
        setBackground(AppTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.setPreferredSize(new Dimension(360, getHeight()));
        controlPanel.setBorder(AppTheme.cardBorder());
        controlPanel.setBackground(AppTheme.SURFACE_MUTED);

        JLabel speedLabel = AppTheme.sectionLabel("Animation Speed");
        speedSlider = new JSlider(10, 1000, 500);
        speedSlider.setInverted(true);
        speedSlider.setMajorTickSpacing(330);
        speedSlider.setPaintTicks(true);
        speedSlider.setOpaque(false);

        JPanel speedPanel = new JPanel(new BorderLayout(0, 8));
        speedPanel.setOpaque(false);
        speedPanel.add(speedLabel, BorderLayout.NORTH);
        speedPanel.add(speedSlider, BorderLayout.CENTER);
        speedPanel.setMaximumSize(new Dimension(320, 64));

        controlPanel.add(speedPanel);
        controlPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        canvasPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                try {
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    drawCanvasBackground(g2d, getWidth(), getHeight());
                    drawCanvas(g2d);
                } finally {
                    g2d.dispose();
                }
            }
        };
        canvasPanel.setOpaque(false);

        canvasCard = new JPanel(new BorderLayout());
        canvasCard.setBackground(Color.WHITE);
        canvasCard.setBorder(AppTheme.cardBorder());
        canvasCard.add(canvasPanel, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, controlPanel, canvasCard);
        splitPane.setDividerLocation(380);
        splitPane.setResizeWeight(0);
        splitPane.setContinuousLayout(true);
        splitPane.setBorder(BorderFactory.createEmptyBorder());
        splitPane.setOpaque(false);

        add(splitPane, BorderLayout.CENTER);

        setupControls();
        AppTheme.styleModuleControls(controlPanel);
    }

    private void drawCanvasBackground(Graphics2D g2d, int width, int height) {
        GradientPaint background = new GradientPaint(0, 0, Color.WHITE, width, height, new Color(239, 246, 255));
        g2d.setPaint(background);
        g2d.fillRoundRect(0, 0, width, height, 22, 22);

        g2d.setColor(new Color(226, 232, 240, 150));
        for (int x = 0; x < width; x += 40) {
            g2d.drawLine(x, 0, x, height);
        }
        for (int y = 0; y < height; y += 40) {
            g2d.drawLine(0, y, width, y);
        }
    }

    protected void sleep() {
        try {
            Thread.sleep(speedSlider.getValue());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected abstract void setupControls();
    protected abstract void drawCanvas(Graphics2D g2d);
}
