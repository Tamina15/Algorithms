package com.tmn.voronoi;

import java.awt.geom.Point2D;
import java.util.List;

public class Diagram {

    Site site;
    List<Cell> cells;
    List<Edge> edges;
    List<Point2D> vertices;
    long execTime;

    public Diagram() {
    }

    public Diagram(Site site) {
        this.site = site;
    }

    @Override
    public String toString() {
        return "Diagram{" + "site=" + "" + ", cells=" + cells + ", edges=" + edges + ", vertices=" + vertices + ", execTime=" + execTime + '}';
    }

}
