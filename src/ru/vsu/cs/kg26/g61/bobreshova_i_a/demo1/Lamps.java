package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Lamps {

    private double x;
    private double y;
    private double w;
    private double h;

    private double dif_x;

    private Color c_base;
    private Color c_light;


    public Lamps(double x, double y, double w, double h, double dif_x,
                 Color c_base, Color c_light){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.dif_x = dif_x;

        this.c_base = c_base;
        this.c_light = c_light;

    }

    public void drawLamps(Graphics2D g){
        g.setColor(c_base);

        // x = 1000, y = 680, dif_x = 300
        // w = 160, h = 150

        int[] x_base_right = {(int)(x + dif_x), (int)(x + w + dif_x), (int)(x + 17 * w / 16 + dif_x), (int)(x + 17 * w / 16 + dif_x), (int)(x + w + dif_x), (int)(x + 3 * w / 4 + dif_x),
                (int)(x + 3 * w / 4 + dif_x), (int)(x + 11 * w / 16 + dif_x), (int)(x + 5 * w / 16 + dif_x), (int)(x + 5 * w / 16 + dif_x), (int)(x + 3 * w / 4 + dif_x), (int)(x + dif_x)};
        int[] y_base_right = {(int)(y), (int)(y - h / 30), (int)(y), (int)(y + h), (int)(y + 31 * h / 30), (int)(y + 31 * h / 30),
                (int)(y + 11 * h / 10), (int)(y + 7 * h / 6), (int)(y + 17 * h / 15), (int)(y + 152 * h / 150), (int)(y + 31 * h / 30), (int)(y + h)};
        g.fillPolygon(x_base_right, y_base_right, x_base_right.length);


        int[] x_base_left = {(int)(x - dif_x), (int)(x - w - dif_x), (int)(x - 17 * w / 16 - dif_x), (int)(x - 17 * w / 16 - dif_x), (int)(x - w - dif_x), (int)(x - 3 * w / 4 - dif_x),
                (int)(x - 3 * w / 4 - dif_x), (int)(x - 11 * w / 16 - dif_x), (int)(x - 5 * w / 16 - dif_x), (int)(x - 5 * w / 16 - dif_x), (int)(x - 3 * w / 4 - dif_x), (int)(x - dif_x)};
        int[] y_base_left = {(int)(y), (int)(y - h / 30), (int)(y), (int)(y + h), (int)(y + 31 * h / 30), (int)(y + 31 * h / 30),
                (int)(y + 11 * h / 10), (int)(y + 7 * h / 6), (int)(y + 17 * h / 15), (int)(y + 152 * h / 150), (int)(y + 31 * h / 30), (int)(y + h)};
        g.fillPolygon(x_base_left, y_base_left, x_base_right.length);


        g.setColor(c_light);

        int[] x_light_right = {(int)(x + w / 16 + dif_x), (int)(x + w / 16 + dif_x), (int)(x + 15 * w / 16 + dif_x), (int)(x + 15 * w / 16 + dif_x)};
        int[] y_light_right = {(int)(y + h / 15), (int)(y + 14 * h / 15), (int)(y + 29 * h / 30), (int)(y + h / 30)};
        g.fillPolygon(x_light_right, y_light_right, x_light_right.length);

        int[] x_light_left = {(int)(x - w / 16 - dif_x), (int)(x - w / 16 - dif_x), (int)(x - 15 * w / 16 - dif_x), (int)(x - 15 * w / 16 - dif_x)};
        int[] y_light_left = {(int)(y + h / 15), (int)(y + 14 * h / 15), (int)(y + 29 * h / 30), (int)(y + h / 30)};
        g.fillPolygon(x_light_left, y_light_left, x_light_left.length);


    }
}
