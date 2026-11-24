package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Face {

    private double x;
    private double y;
    private double w;
    private double h;

    private double w_eye;
    private double h_eye;

    private Color c_line;

    public Face(double x, double y, double w, double h,
                double w_eye, double h_eye, Color c_line){

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.w_eye = w_eye;
        this.h_eye = h_eye;

        this.c_line = c_line;

    }

    public void drawFace(Graphics2D g){

        g.setColor(c_line);

        // w = 90, h = 110
        // x = 310, y = 120
        // x0 = 355, y0 = 120

        double x0 = x + w / 2; double y0 = y;

        int[] x_list_left = {(int)(x0), (int)(x0 - 5 * w / 18), (int)(x0 - w / 2), (int)(x0 - w / 2), (int)(x0 - 5 * w / 18), (int)(x0)};
        int[] y_list_left = {(int)(y0), (int)(y0), (int)(y0 + 2 * h / 11), (int)(y0 + 7 * h / 11), (int)(y0 + 10 * h / 11), (int)(y0 + h)};
        g.drawPolyline(x_list_left, y_list_left, x_list_left.length);

        int[] x_list_right = {(int)(x0), (int)(x0 + 5 * w / 18), (int)(x0 + w / 2), (int)(x0 + w / 2), (int)(x0 + 5 * w / 18), (int)(x0)};
        int[] y_list_right = {(int)(y0), (int)(y0), (int)(y0 + 2 * h / 11), (int)(y0 + 7 * h / 11), (int)(y0 + 10 * h / 11), (int)(y0 + h)};
        g.drawPolyline(x_list_right, y_list_right, x_list_right.length);

        double dif_x = 40;

        for (int x_eye = (int)(x0 - 7 * w / 18); x_eye <= (int)(x0 - 7 * w / 18 + dif_x); x_eye += dif_x){
            g.fillOval(x_eye, (int)(y0 + 4 * h / 11), (int)(w_eye), (int)(h_eye));
        }

        g.drawLine((int)(x0 - w / 6), (int)(y0 + 8 * h / 11), (int)(x0 + w / 6), (int)(y0 + 8 * h / 11));


    }
}
