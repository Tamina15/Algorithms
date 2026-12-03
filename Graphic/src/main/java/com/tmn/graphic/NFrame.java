package com.tmn.graphic;

import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;

public class NFrame extends JFrame implements NUpdatable {

    public long fps, ups;
    public int fpsCount, upsCount;
    private final List<NUpdatable> updatables = new ArrayList<>();
    private long upsPrevious, fpsPrevious;

    public NFrame() {
        super();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setEnabled(true);
        upsPrevious = System.nanoTime();
        fpsPrevious = System.nanoTime();
    }

    @Override
    protected void addImpl(Component comp, Object constraints, int index) {
        super.addImpl(comp, constraints, index);
        if (comp instanceof NUpdatable u) {
            updatables.add(u);
        }
    }

    @Override
    public void repaint(long tm, int x, int y, int width, int height) {
        super.repaint(tm, x, y, width, height);
        fpsCount++;
        if (System.nanoTime() - fpsPrevious > 1000000000) {
            fps = fpsCount;
            fpsCount = 0;
            fpsPrevious += 1000000000;
        }
    }

    @Override
    public void update() {
        upsCount++;
        if (System.nanoTime() - upsPrevious > 1000000000) {
            ups = upsCount;
            upsCount = 0;
            upsPrevious += 1000000000;
        }
        updatables.forEach((t) -> {
            t.update(fps, ups);
        });
    }

}
