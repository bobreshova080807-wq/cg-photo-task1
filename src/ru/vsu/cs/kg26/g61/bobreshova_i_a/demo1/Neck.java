package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Neck {

    private double x;
    private double y;
    private double w;
    private double h;

    private Color c_line;
    private Color c_red;

    public Neck(double x, double y, double w, double h, Color c_line, Color c_red){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.c_line = c_line;
        this.c_red = c_red;

    }

    public void drawNeck(Graphics2D g){

        g.setColor(c_line);

        g.setStroke(new BasicStroke(2f));

        // w = 110 , h = 110
        // x = 90, y = 120
        // x0 = 145, y0 = 120

        double x0 = (x + w / 2); double y0 = y;

        int[] x_list_left = {(int)(x0), (int)(x0 - 7 * w / 22), (int)(x0 - 7 * w / 22), (int)(x0 - 5 * w / 22), (int)(x0 - 5 * w / 22), (int)(x0 - w / 2), (int)(x0)};
        int[] y_list_left = {(int)(y0), (int)(y0), (int)(y0 + 7 * h / 22), (int)(y0 + 9 * h / 22), (int)(y0 + 8 * h / 11), (int)(y0 + h), (int)(y0 + h)};
        g.drawPolyline(x_list_left, y_list_left, x_list_left.length);

        int[] x_list_right = {(int)(x0), (int)(x0 + 7 * w / 22), (int)(x0 + 7 * w / 22), (int)(x0 + 5 * w / 22), (int)(x0 + 5 * w / 22), (int)(x0 + w / 2), (int)(x0)};
        int[] y_list_right = {(int)(y0), (int)(y0), (int)(y0 + 7 * h / 22), (int)(y0 + 9 * h / 22), (int)(y0 + 8 * h / 11), (int)(y0 + h), (int)(y0 + h)};
        g.drawPolyline(x_list_right, y_list_right, x_list_right.length);

        int[] x_jaw = {(int)(x0 - 5 * w / 22), (int)(x0 - w / 11), (int)(x0 + w / 11), (int)(x0 + 5 * w / 22)};
        int[] y_jaw = {(int)(y0 + 9 * h / 22), (int)(y0 + 6 * h / 11), (int)(y0 + 6 * h / 11), (int)(y0 + 9 * h / 22)};
        g.drawPolyline(x_jaw, y_jaw, x_jaw.length);

        g.drawLine((int)(x0 - w / 11), (int)(y0 + 7 * h / 22), (int)(x0 + w / 11), (int)(y0 + 7 * h / 22));


        double x_d = 8; double y_d = 10;
        double w_d = (int)(5 * w / 22) - 1;

        double x_cur = x0 - w_d;
        double y_cur = y0 + 8 * h / 11;

        g.setColor(c_red);

        for (int i = 0; i < 3; i++) {

            int[] x_diamonds = {(int)(x_cur), (int)(x_cur + w_d - 2 * x_d), (int)(x_cur + w_d - x_d), (int)(x_cur + w_d - 2 * x_d)};
            int[] y_diamonds = {(int)(y_cur), (int)(y_cur - y_d), (int)(y_cur), (int)(y_cur + y_d)};

            g.fillPolygon(x_diamonds, y_diamonds, x_diamonds.length);

            g.setColor(c_line);
            g.drawPolygon(x_diamonds, y_diamonds, x_diamonds.length);

            g.setColor(c_red);

            x_cur = x_diamonds[2];
        }

    }
}
