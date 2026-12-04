package com.tmn.graphic;

import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;

public class NViewPort extends Rectangle.Double {

    private final int viewPortBuffer;
    private final Rectangle.Double originalViewPort;

    public NViewPort(int width, int height) {
        viewPortBuffer = 150;
        int halfBuffer = viewPortBuffer / 2;
        int w = width + viewPortBuffer;
        int h = height + viewPortBuffer;
        int oX = (width - w) / 2 - halfBuffer;
        int oY = (height - h) / 2 - halfBuffer;
        this.x = oX;
        this.y = oY;
        this.width = w + viewPortBuffer;
        this.height = h + viewPortBuffer;
        this.originalViewPort = new Rectangle2D.Double(oX, oY, this.width, this.height);
    }

    public void center(double originX, double originY, double scale) {
        width = originalViewPort.width / scale;
        height = originalViewPort.height / scale;
        this.x = (originalViewPort.x - originX) / scale;
        this.y = (originalViewPort.y - originY) / scale;
    }

    public void drag(double originX, double originY, double scale) {
        this.x = (originalViewPort.x - originX) / scale;
        this.y = (originalViewPort.y - originY) / scale;
    }

    public void moveOriginal(double dx, double dy) {
        originalViewPort.width += dx;
        originalViewPort.height += dy;
    }

    public int getViewPortBuffer() {
        return viewPortBuffer;
    }

    public Rectangle.Double getOriginalViewPort() {
        return originalViewPort;
    }

}
