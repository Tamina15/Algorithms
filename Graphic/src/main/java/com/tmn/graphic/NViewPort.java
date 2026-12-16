package com.tmn.graphic;

import java.awt.geom.Rectangle2D;

public class NViewport extends Rectangle2D.Double {

    private final int buffer = 150;
    private final Rectangle2D.Double originalViewport;

    public NViewport(int width, int height) {
        this(width, height, 1);
    }

    public NViewport(int width, int height, double scale) {
        double w = width * scale;
        double h = height * scale;
        this.x = (width - w - buffer) / 2;
        this.y = (height - h - buffer) / 2;
        this.width = w + buffer;
        this.height = h + buffer;
        this.originalViewport = new Rectangle2D.Double(x, y, this.width, this.height);
    }

    public void moveTo(NTransform transform) {
        moveTo(transform.getOriginX(), transform.getOriginY(), transform.getScale());
    }

    public void moveTo(double originX, double originY, double scale) {
        width = originalViewport.width / scale;
        height = originalViewport.height / scale;
        x = (originalViewport.x - originX) / scale;
        y = (originalViewport.y - originY) / scale;
    }

    public void resizeOriginalBy(int dw, int dh) {
        originalViewport.width += dw;
        originalViewport.height += dh;
    }

    public int getViewportBuffer() {
        return buffer;
    }

    public Rectangle2D getOriginalViewport() {
        return originalViewport;
    }

}
