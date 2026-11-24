package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Vessels {
    private double x1;
    private double y1;
    private double x2;
    private double y2;
    private Color c_red;

    public Vessels(double x1, double y1, double x2, double y2, Color c_red) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.c_red = c_red;
    }

    public void drawVessels(Graphics2D g) {
        g.setColor(c_red);
        g.drawLine((int)(x1), (int)(y1), (int)(x2), (int)(y2));
    }
}