package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Clouds implements Updatable {
    private double x;
    private double y;
    private double vx;

    private final int horSize;
    private final int vertSize;
    private final Color c;

    public Clouds(double x, double y, double vx, int horSize, int vertSize, Color c) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.horSize = horSize;
        this.vertSize = vertSize;
        this.c = c;
    }

    @Override
    public void update(double dt) {
        x += vx * dt;
    }

    private double getTrueLeft() {
        return x - (horSize * 5.0 / 6.0);
    }


    private double getTrueRight() {
        return (x - horSize / 6.0) + horSize;
    }

    public boolean isFullyOutRight(double skyRight) {
        return getTrueLeft() > (skyRight + 0.5);
    }

    public boolean hasEnteredSky(double skyLeft) {
        return getTrueRight() > (skyLeft - 0.5);
    }

    public void respawn(double skyLeft, double skyTop, double skyBottom) {
        this.x = skyLeft - horSize;
        this.y = skyTop + Math.random() * (skyBottom - skyTop);
        this.vx = 15 + Math.random() * 25;
    }

    public void drawClouds(Graphics2D g) {
        g.setColor(c);
        g.fillOval((int)(x - horSize / 2.0), (int)(y - vertSize), horSize, vertSize);
        g.fillOval((int)(x - horSize * 5.0 / 6.0), (int)(y - vertSize / 2.0), horSize, vertSize);
        g.fillOval((int)(x - horSize / 6.0), (int)(y - vertSize / 2.0), horSize, vertSize);
    }
}