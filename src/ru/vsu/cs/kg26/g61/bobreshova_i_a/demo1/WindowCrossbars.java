package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class WindowCrossbars {

    private double x;
    private double y;
    private double w;
    private double h;

    private double dif;

    private Color c;

    public WindowCrossbars(double x, double y, double w, double h, double dif, Color c){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.dif = dif;
        this.c = c;

    }


    public void drawWindowCrossbars(Graphics2D g){

        g.setColor(c);

        g.fillRect((int)(x - dif), (int)(y), (int)(w), (int)(h));
        g.fillRect((int)(x),(int)(y), (int)(w), (int)(h));
        g.fillRect((int)(x + dif), (int)(y), (int)(w), (int)(h));

    }
}
