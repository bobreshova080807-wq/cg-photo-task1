package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.geom.Arc2D;

public class RightPictures {

    private double x;
    private double y;
    private double w;
    private double h;

    private Color c_day;
    private Color c_night;
    private Color c_sunrise;
    private Color c_line;
    private Color c_red;
    private Color c_moon;

    public RightPictures(double x, double y, double w, double h,
                         Color c_sunrise, Color c_day, Color c_night, Color c_line, Color c_red, Color c_moon){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.c_sunrise = c_sunrise;
        this.c_day = c_day;
        this.c_night = c_night;
        this.c_line = c_line;
        this.c_red = c_red;
        this.c_moon = c_moon;
    }

    public void drawRightPictures(Graphics2D g){

        double dif_x = 210; double dif_y = 185;

        g.setColor(c_sunrise);
        g.fillRect((int)(x + dif_x),(int)(y + 10 * h / 13),(int)(w),(int)(3 * h / 13));
        g.fillRect((int)(x + dif_x),(int)(y + 10 * h / 13 + 2 * dif_y),(int)(w),(int)(3 * h / 13));

        g.setColor(c_day);
        g.fillRect((int)(x),(int)(y + 10 * h / 13 + dif_y),(int)(w),(int)(3 * h / 13));

        g.setColor(c_night);
        g.fillRect((int)(x),(int)(y + 10 * h / 13 + 3 * dif_y),(int)(w),(int)(3 * h / 13));


        g.setColor(c_line);

        g.drawLine((int)(x), (int)(y + 10 * h / 13 + dif_y), (int)(x + w), (int)(y + 10 * h / 13 + dif_y));
        g.drawLine((int)(x), (int)(y + 10 * h / 13 + 3 * dif_y), (int)(x + w), (int)(y + 10 * h / 13 + 3 * dif_y));
        g.drawLine((int)(x + dif_x), (int)(y + 10 * h / 13), (int)(x + dif_x + w), (int)(y + 10 * h / 13));
        g.drawLine((int)(x + dif_x), (int)(y + 10 * h / 13 + 2 * dif_y), (int)(x + dif_x + w), (int)(y + 10 * h / 13 + 2 * dif_y));


        g.setColor(c_red);

        double r = 30;

        Arc2D.Double arc_sunrise = new Arc2D.Double((int)(x + dif_x + 2 * w / 13),(int)(y + 17 * h / 26), (int)(r), (int)(r),0,180, Arc2D.CHORD);
        g.fill(arc_sunrise);

        Arc2D.Double arc_sunset = new Arc2D.Double((int)(x + dif_x + 8 * w / 13),(int)(y + 17 * h / 26 + 2 * dif_y), (int)(r), (int)(r),0,180, Arc2D.CHORD);
        g.fill(arc_sunset);

        g.fillOval((int)(x + 5 * w / 13),(int)(y + dif_y + 3 * h / 13), (int)(r), (int)(r));


        g.setColor(c_moon);
        g.fillOval((int)(x + 5 * w / 13) ,(int)(y + 3 * dif_y + 5 * h / 26), (int)(r), (int)(r));


        g.setColor(c_line);

        g.drawArc((int)(x + dif_x + 2 * w / 13),(int)(y + 17 * h / 26), (int)(r), (int)(r),0,180);
        g.drawArc((int)(x + dif_x + 8 * w / 13),(int)(y + 17 * h / 26 + 2 * dif_y), (int)(r), (int)(r),0,180);

        g.drawOval((int)(x + 5 * w / 13),(int)(y + dif_y + 3 * h / 13), (int)(r), (int)(r));
        g.drawOval((int)(x + 5 * w / 13) ,(int)(y + 3 * dif_y + 5 * h / 26), (int)(r), (int)(r));


        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.setColor(c_red);
        g.drawString("STOP", (int)(x + 16 * w / 130), (int)(y + 15 * h / 26));
        g.drawString("THINK", (int)(x + dif_x + w / 13), (int)(y + dif_y + 8 * h / 13));
        g.drawString("ABOUT", (int)(x + 2 * w / 130), (int)(y + 2 * dif_y + 15 * h /26));
        g.drawString("IT", (int)(x + dif_x + 24 * w / 65), (int)(y + 3 * dif_y + 15 * h / 26));

        g.setFont(new Font("Arial", Font.PLAIN, 36));
        g.setColor(c_line);
        g.drawString("STOP", (int)(x + 18 * w / 130), (int)(y + 15 * h / 26));
        g.drawString("THINK", (int)(x + dif_x + w / 13), (int)(y + dif_y + 8 * h / 13));
        g.drawString("ABOUT", (int)(x + 5 * w / 130), (int)(y + 2 * dif_y + 15 * h / 26));
        g.drawString("IT", (int)(x + dif_x + 24 * w / 65), (int)(y + 3 * dif_y + 15 * h / 26));

    }
}
