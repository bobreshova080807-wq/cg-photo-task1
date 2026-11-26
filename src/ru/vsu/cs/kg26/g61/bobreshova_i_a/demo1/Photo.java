package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Photo {

    private double x0;
    private double y0;
    private double w;
    private double h;

    private Color c_frame;

    public Photo(double x0, double y0, double w, double h, Color c_frame){
        this.x0 = x0;
        this.y0 = y0;
        this.w = w;
        this.h = h;

        this.c_frame = c_frame;
    }


    public void drawPhoto(Graphics2D g, int dif, Color cur_photo){

        g.setStroke(new BasicStroke(1f));
        int dif_photo = 10;

        g.setColor(c_frame);
        int[] x_frame = {(int)(x0 - w / 2), (int)(x0 - 47 * w / 110), (int)(x0 + 47 * w / 110), (int)(x0 + w / 2)};
        int[] y_frame = {(int)(y0) + dif, (int)(y0 - h) + dif, (int)(y0 - h) + dif, (int)(y0) + dif};
        g.fillPolygon(x_frame, y_frame, x_frame.length);


        g.setColor(cur_photo);
        int[] x_color = {(int)(x0 - w / 2 + dif_photo), (int)(x0 - 47 * w / 110 + dif_photo), (int)(x0 + 47 * w / 110 - dif_photo), (int)(x0 + w / 2 - dif_photo)};
        int[] y_color = {(int)(y0 - dif_photo) + dif, (int)(y0 - h + dif_photo) + dif, (int)(y0 - h + dif_photo) + dif, (int)(y0 - dif_photo) + dif};
        g.fillPolygon(x_color, y_color, x_color.length);


        g.setColor(c_frame);
        int[] x1 = {(int)(x0 - w / 2), (int)(x0 - 53 * w / 110), (int)(x0 + 53 * w / 110), (int)(x0 + w / 2)};
        int[] y1 = {(int)(y0) + dif, (int)(y0 - h / 7) + dif, (int)(y0 - h / 7) + dif, (int)(y0) + dif};
        g.fillPolygon(x1, y1, x1.length);

    }
}
