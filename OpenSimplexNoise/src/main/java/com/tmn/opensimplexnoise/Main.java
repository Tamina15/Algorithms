package com.tmn.opensimplexnoise;

import com.tmn.graphic.NMain;
import com.tmn.graphic.NPanel;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    static class Panel extends NPanel {

        BufferedImage image;
        double increment = 0.015d, zoff = 0.5d, zincrement = 0.02d;
        double xCoor, yCoor, xc, yc;
        int[] pixels;

        public Panel(int width, int height) {
            super(width, height);
            image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
            parts = dxy(width, height, 1, 2);
            t = new double[parts.length];
            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_Q ->
                            zoff += zincrement;
                        case KeyEvent.VK_E ->
                            zoff += zincrement;
                        case KeyEvent.VK_A ->
                            xCoor += 0.05;
                        case KeyEvent.VK_D ->
                            xCoor -= 0.05;
                        case KeyEvent.VK_W ->
                            yCoor += 0.05;
                        case KeyEvent.VK_S ->
                            yCoor -= 0.05;
                    }
                }
            });
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    xc = xCoor;
                    yc = yCoor;
                }
            });
        }

        @Override
        protected void drag(MouseEvent e) {
            if (e.isShiftDown()) {
                double dx = ((e.getX() - transform.getAnchorX()));
                double dy = ((e.getY() - transform.getAnchorY()));
                xCoor = xc - dx * 0.02;
                yCoor = yc - dy * 0.02;
            } else {
                super.drag(e);
            }
        }

        @Override
        protected void zoom(MouseWheelEvent e) {
            if (e.isShiftDown()) {
                if (e.getWheelRotation() < 0) {
                    increment /= 1.05;
                } else if (e.getWheelRotation() > 0) {
                    increment *= 1.05;
                }
            } else {
                super.zoom(e);
            }
        }

        @Override
        public void draw(Graphics2D g2d) {
            g2d.drawImage(image, null, 0, 0);
        }

        @Override
        public void drawOriginal(Graphics2D g2d) {
            g2d.setColor(Color.white);
            g2d.fillRect(0, 0, 50, t.length * 20 + 50);
            g2d.setColor(Color.black);
            g2d.drawString("" + fps, 0, 10);
            g2d.drawString("" + ups, 0, 30);
            for (int i = 0; i < t.length; i++) {
                g2d.drawString(t[i] + "", 0, 20 * i + 50);
            }
        }

        public void genNoise(double x, double y, double z, int w0, int h0, int w1, int h1) {
            double xoff = x + w0 * increment;
            for (int i = w0; i < w1; i++) {
                xoff += increment;
                double yoff = y + h0 * increment;
                for (int j = h0; j < h1; j++) {
                    yoff += increment;
                    double value = OpenSimplex2S.noise3_ImproveXZ(1, xoff, yoff, z);
                    int rgb = 0x010101 * (int) ((value + 1) * 127.5);
                    pixels[j * image.getWidth() + i] = rgb;
                }
            }
        }

        public void timedGenNoise(int i, double x, double y, double z, int w0, int h0, int w1, int h1) {
            long start = System.nanoTime();
            genNoise(x, y, z, w0, h0, w1, h1);
            long end = System.nanoTime();
            double time = (end - start) * 1.0 / 1000000;
            t[i] = time;
        }

        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();
        int[][] parts;
        double[] t;
        double fps, ups;

        @Override
        public void update(double fps, double ups) {
            this.fps = fps;
            this.ups = ups;
            for (int[] part : parts) {
                executor.submit(() -> timedGenNoise(part[0], xCoor, yCoor, zoff, part[1], part[2], part[3], part[4]));
            }
//            zoff += zincrement;
//            if (zoff > 1000) {
//                zincrement = -zincrement;
//            }
        }

        /**
         * Partition a rectangle into many equal-size rectangles.
         *
         * @param width width of the rectangle
         * @param height height of the rectangle
         * @param dw number of rows
         * @param dh number of columns
         * @return An array of array of integer denotes the start and end points
         * of each rectangles, in the follow format: {index, start x-coordinate,
         * start y-coordinate, end x-coordinate, end y-coordinate}
         */
        private int[][] dxy(int width, int height, int dw, int dh) {
            int w = width / dw;
            int h = height / dh;
            int l = dw * dh;
            int[][] result = new int[l][5];
            int hi = -1;
            for (int i = 0; i < l; i++) {
                int[] row = new int[5];
                row[0] = i;
                int wi = i % dw;
                row[1] = w * wi;
                row[3] = w * (wi + 1);
                if (wi == 0) {
                    hi++;
                }
                row[2] = h * hi;
                row[4] = h * (hi + 1);
                result[i] = row;
            }
            return result;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        NMain main = new NMain(new Panel(800, 600));
        main.run();
    }
}
