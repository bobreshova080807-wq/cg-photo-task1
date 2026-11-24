package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Hand {

    private double x0;
    private double y0;
    private double w;
    private double h;

    private Color c_line;
    private Color c_red;

    public Hand(double x0, double y0, double w, double h, Color c_line, Color c_red) {
        this.x0 = x0;
        this.y0 = y0;
        this.w = w;
        this.h = h;
        this.c_line = c_line;
        this.c_red = c_red;
    }

    public void drawHand(Graphics2D g) {

        g.setColor(c_line);

        int[] x_hand = {(int) (x0 + 19 * w / 20), (int) (x0 + 3 * w / 40), (int) (x0 + 3 * w / 20), (int) (x0 + 3 * w / 40), (int) (x0 + 3 * w / 20), (int) (x0 + w / 20),
                (int) (x0), (int) (x0 + w / 20), (int) (x0 + w / 5), (int) (x0 + 13 * w / 40), (int) (x0 + 9 * w / 20), (int) (x0 + 3 * w / 8),
                (int) (x0 + 11 * w / 20), (int) (x0 + 7 * w / 10), (int) (x0 + 23 * w / 40), (int) (x0 + 4 * w / 5), (int) (x0 + 37 * w / 40), (int) (x0 + 4 * w / 5),
                (int) (x0 + 9 * w / 10), (int) (x0 + w), (int) (x0 + 37 * w / 40), (int) (x0 + 29 * w / 40), (int) (x0 + 19 * w / 20), (int) (x0 + 19 * w / 20)};

        int[] y_hand = {(int) (y0), (int) (y0), (int) (y0 + h / 10), (int) (y0 + h / 5), (int) (y0 + h / 3), (int) (y0 + 2 * h / 3),
                (int) (y0 + 11 * h / 15), (int) (y0 + 9 * h / 10), (int) (y0 + 53 * h / 60), (int) (y0 + 29 * h / 30), (int) (y0 + 73 * h / 75), (int) (y0 + 21 * h / 25),
                (int) (y0 + h), (int) (y0 + 299 * h / 300), (int) (y0 + 251 * h / 300), (int) (y0 + 24 * h / 25), (int) (y0 + 143 * h / 150), (int) (y0 + 62 * h / 75),
                (int) (y0 + 139 * h / 150), (int) (y0 + 11 * h / 12), (int) (y0 + 47 * h / 60), (int) (y0 + 69 * h / 100), (int) (y0 + 13 * h / 30), (int) (y0)};

        g.drawPolyline(x_hand, y_hand, x_hand.length);


        g.drawLine((int) (x0 + w / 5), (int) (y0 + 53 * h / 60), (int) (x0 + 7 * w / 40), (int) (y0 + 49 * h / 60));


        double w_nail = 3;
        double h_nail = 12;

        g.fillOval((int) (x0 + w / 20), (int) (y0 + 87 * h / 100), (int) (w_nail), (int) (h_nail));
        g.fillOval((int) (x0 + 7 * w / 20), (int) (y0 + 19 * h / 20), (int) (4 * w_nail / 3), (int) (h_nail));
        g.fillOval((int) (x0 + 23 * w / 40), (int) (y0 + 59 * h / 60), (int) (5 * w_nail / 3), (int) (h_nail));
        g.fillOval((int) (x0 + 33 * w / 40), (int) (y0 + 47 * h / 50), (int) (4 * w_nail / 3), (int) (h_nail));
        g.fillOval((int) (x0 + 37 * w / 40), (int) (y0 + 9 * h / 10), (int) (w_nail), (int) (h_nail));


        g.drawLine((int)(x0 + w / 20), (int)(y0 + 2 * h / 3), (int)(x0 + 2 * w / 5), (int)(y0 + 73 * h / 100));
        g.drawLine((int)(x0 + 2 * w / 5), (int)(y0 + 17 * h / 60), (int)(x0 + 23 * w / 40), (int)(y0 + h / 10));
        g.drawLine((int)(x0 + 2 * w / 5), (int)(y0 + 167 * h / 300), (int)(x0 + w / 20), (int)(y0 + 2 * h / 3));
        g.drawLine((int)(x0 + 2 * w / 5), (int)(y0 + 167 * h / 300), (int)(x0 + 2 * w / 5), (int)(y0 + 83 * h / 300));
        g.drawLine((int)(x0 + 2 * w / 5), (int)(y0 + 167 * h / 300), (int)(x0 + 23 * w / 40), (int)(y0 + 17 * h / 60));
        g.drawLine((int)(x0 + 2 * w / 5), (int)(y0 + 167 * h / 300), (int)(x0 + 29 * w / 40), (int)(y0 + 69 * h / 100));
        g.drawLine((int)(x0 + 23 * w / 40), (int)(y0 + 17 * h / 60), (int)(x0 + 23 * w / 40), (int)(y0 + h / 10));
        g.drawLine((int)(x0 + 29 * w / 40), (int)(y0 + 69 * h / 100), (int)(x0 + 2 * w / 5), (int)(y0 + 73 * h / 100));


        drawFlower(g, (int)(x0 + 13 * w / 40), (int)(y0 + 11 * h / 20), (int)(w / 4), (int)(h / 30), (int)(w / 4), c_red, c_line);
        drawFlower(g, (int)(x0 + 13 * w / 40), (int)(y0 + 17 * h / 60), (int)(w / 4), (int)(h / 30), (int)(w / 4), c_red, c_line);
        drawFlower(g, (int)(x0 + 9 * w / 20), (int)(y0 + h / 10), (int)(w / 4), (int)(h / 30), (int)(w / 4), c_red, c_line);
        drawFlower(g, (int)(x0 + 13 * w / 40), (int)(y0 + 43 * h / 60), (int)(w / 4), (int)(h / 30), (int)(w / 4), c_red, c_line);

    }

    public void drawFlower(Graphics2D g, int x0, int y0, int red_w, int red_h, int c_r, Color c_red, Color c_line) {

        g.setColor(c_red);

        g.fillOval(x0 - red_w / 2, y0, red_w, red_h);
        g.fillOval(x0 , y0 + red_h / 2, red_w, red_h);
        g.fillOval(x0 + red_w / 2, y0, red_w, red_h);
        g.fillOval(x0, y0 - red_h / 2, red_w, red_h);

        g.setColor(c_line);
        g.fillOval(x0, y0, c_r, c_r);
    }
}
