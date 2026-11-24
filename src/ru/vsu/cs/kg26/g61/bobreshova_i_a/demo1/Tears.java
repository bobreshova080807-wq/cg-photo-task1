package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Tears{
    private double x;
    private double y;
    private double w;
    private double h;
    private Color c_red;

    public Tears(double x, double y, double w, double h, Color c_red) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.c_red = c_red;
    }

    public void drawTears(Graphics2D g) {
        g.setColor(c_red);
        g.fillOval((int)(x), (int)(y), (int)(w), (int)(h));
    }
}
