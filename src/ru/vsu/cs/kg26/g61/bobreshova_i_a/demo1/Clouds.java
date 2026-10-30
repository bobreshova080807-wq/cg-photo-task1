package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;
import java.awt.*;

public class Clouds {
    private double x;
    private double y;

    private int horSize;
    private int vertSize;

    Color c;

    public Clouds(double x, double y, int horSize, int vertSize, Color c) {
        this.x = x;
        this.y = y;
        this.horSize = horSize;
        this.vertSize = vertSize;
        this.c = c;
    }

    public void drawClouds(Graphics2D g) {
        g.setColor(c);
        g.fillOval((int)(x - horSize / 2), (int)(y - vertSize), horSize, vertSize);
        g.fillOval((int)(x - horSize * 5 / 6), (int)(y - vertSize / 2), horSize, vertSize);
        g.fillOval((int)(x - horSize / 6), (int)(y - vertSize / 2), horSize, vertSize);
    }
}