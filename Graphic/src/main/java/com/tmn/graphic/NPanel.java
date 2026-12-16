package com.tmn.graphic;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Line2D;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class NPanel extends JPanel implements NUpdatable {

    public int width, height;
    protected double mouseWorldX, mouseWorldY;
    protected NTransform transform;
    protected NViewport viewPort;

    public NPanel() {
        this(Toolkit.getDefaultToolkit().getScreenSize());
    }

    public NPanel(Dimension d) {
        this(d.width, d.height);
    }

    public NPanel(int width, int height) {
        super();
        this.width = width;
        this.height = height;

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.BLACK);
        setFocusable(true);

        transform = new NTransform();
        viewPort = new NViewport(width, height, 1 / 2d);

        addMouseListeners();
        addComponentListener0();
    }

    private void addComponentListener0() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent componentEvent) {
                Component c = componentEvent.getComponent();
                if (c instanceof NPanel panel) {
                    int dx = (getWidth() - panel.width);
                    int dy = (getHeight() - panel.height);
                    panel.width = getWidth();
                    panel.height = getHeight();
                    viewPort.resizeOriginalBy(dx, dy);
                    viewPort.moveTo(transform);
                }
            }
        });
    }

    private void addMouseListeners() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    setAnchorPoint(e);
                }
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                move(e);
                if (SwingUtilities.isLeftMouseButton(e)) {
                    drag(e);
                }
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                move(e);
            }
        });

        addMouseWheelListener((MouseWheelEvent e) -> zoom(e));
    }

    public void resetTransform() {
        transform.resetTransform();
        viewPort.moveTo(transform);
    }

    public void resetScale() {
        transform.resetScale();
        viewPort.moveTo(transform);
    }

    public void resetTranslate() {
        transform.resetTranslate();
        viewPort.moveTo(transform);
    }

    protected void setAnchorPoint(MouseEvent e) {
        transform.setAnchorPoint(e);
    }

    protected void drag(MouseEvent e) {
        transform.drag(e);
        viewPort.moveTo(transform);
    }

    protected void move(MouseEvent e) {
        mouseWorldX = (e.getX() - transform.getOriginX()) / transform.getScale();
        mouseWorldY = (e.getY() - transform.getOriginY()) / transform.getScale();
    }

    protected void zoom(MouseWheelEvent e) {
        transform.zoom(e);
        viewPort.moveTo(transform);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Save the original AffineTransform
        AffineTransform at = g2d.getTransform();

        // Apply scaling
        g2d.transform(transform.getTransform());

        draw(g2d);

        // Restore the original AffineTransform
        g2d.setTransform(at);

        drawOriginal(g2d);

        // Restore the original AffineTransform
        g2d.setTransform(at);
    }

    public void draw(Graphics2D g2d) {
        g2d.setColor(Color.white);
        g2d.fillRect(50, 50, 50, 50);
        g2d.setColor(Color.green);
        g2d.drawLine(getWidth() / 2, getHeight() / 2, getWidth() / 2, getHeight() / 2);
        Line2D l = new Line2D.Double(mouseWorldX, mouseWorldY, mouseWorldX, mouseWorldY);
        g2d.draw(l);
        g2d.drawRect(0, 0, getWidth(), getHeight());
        g2d.setColor(Color.white);
        g2d.draw(viewPort);
    }

    public void drawOriginal(Graphics2D g2d) {
        g2d.setColor(Color.white);
        g2d.drawString(transform.toString(), 0, 10);
    }

    @Override
    public void update() {
    }

    public double getScale() {
        return transform.getScale();
    }

    public void setZoomFactor(double zoomFactor) {
        transform.setZoomFactor(zoomFactor);
    }
}
