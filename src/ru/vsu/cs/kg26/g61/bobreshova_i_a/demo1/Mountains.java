package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Mountains {


    private double x;
    private double y;
    private double w;
    private double h;
    private Color c;

    public Mountains(double x, double y, double w, double h, Color c){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.c = c;
    }

    public void drawMountains(Graphics2D g){
        g.setColor(c);

        Polygon mountain = new Polygon();
        mountain.addPoint((int)(x), (int)(y));
        mountain.addPoint((int)(x + w / 2), (int)(y - h));
        mountain.addPoint((int)(x + w), (int)(y));

        g.fillPolygon(mountain);

    }
}
