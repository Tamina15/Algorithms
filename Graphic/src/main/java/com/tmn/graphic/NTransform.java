package com.tmn.graphic;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.geom.AffineTransform;

/**
 *
 * @author NhatTranMinh
 */
public class NTransform {

    private final AffineTransform transform;

    private double originX, originY, oldOriginX, oldOriginY;
    private double anchorX, anchorY;
    private double scale = 1;
    private final double minScale = 0.15, maxScale = 15.3674;
    private double scaleFactor = 1.05, inversedScaleFactor = 1 / scaleFactor;

    public NTransform() {
        transform = new AffineTransform();
    }

    public void setAnchorPoint(MouseEvent e) {
        oldOriginX = originX;
        oldOriginY = originY;

        anchorX = e.getX();
        anchorY = e.getY();
    }

    public void drag(MouseEvent e) {
        double dx = ((e.getX() - anchorX));
        double dy = ((e.getY() - anchorY));

        originX = oldOriginX + dx;
        originY = oldOriginY + dy;
    }

    public void zoom(MouseWheelEvent e) {
        double oldScale = scale;

        if (e.getWheelRotation() < 0) {
            scale *= scaleFactor;
        } else if (e.getWheelRotation() > 0) {
            scale *= inversedScaleFactor;
        }

        if (Math.abs(scale - 1) < 0.04) {
            scale = 1;
        } else {
//            scale = Math.clamp(scale, minScale, maxScale);
        }

        if (scale == oldScale) {
            return;
        }

        int x = e.getX();
        int y = e.getY();

        // World position currently under the mouse
        double worldX = (x - originX) / oldScale;
        double worldY = (y - originY) / oldScale;

        // Move origin so the same world point stays under the mouse
        originX = x - worldX * scale;
        originY = y - worldY * scale;
    }

    public void resetTranslate() {
        oldOriginX = 0;
        oldOriginY = 0;

        originX = 0;
        originY = 0;

        anchorX = 0;
        anchorY = 0;
    }

    public void resetScale() {
        scale = 1;
    }

    public void resetTransform() {
        resetScale();
        resetTranslate();
    }

    public AffineTransform getTransform() {
        transform.setTransform(scale, 0, 0, scale, originX, originY);
        return transform;
    }

    public double getScale() {
        return scale;
    }

    public void setZoomFactor(double zoomFactor) {
        this.scaleFactor = zoomFactor;
        inversedScaleFactor = 1 / this.scaleFactor;
    }

    public double getOriginX() {
        return originX;
    }

    public double getOriginY() {
        return originY;
    }

    public double getAnchorX() {
        return anchorX;
    }

    public double getAnchorY() {
        return anchorY;
    }

    @Override
    public String toString() {
        return "NTranform: Origin(" + originX + ", " + originY + "), Scale: " + scale;
    }
}
