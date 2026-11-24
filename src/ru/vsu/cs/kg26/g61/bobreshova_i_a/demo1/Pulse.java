package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Pulse {

    private double x0;
    private double y0;
    private Color c;

    public Pulse(double x0, double y0, Color c){
        this.x0 = x0;
        this.y0 = y0;
        this.c = c;
    }

    public void drawPulse(Graphics2D g){

        g.setStroke(new BasicStroke(2f));

        g.setColor(c);

        double x_dash = 30;
        double x_step = 5;

        int[] x = {0, (int)(x_dash), (int)(x_dash + x_step), (int)(x_dash + 2 * x_step),  (int)(x_dash + 3 * x_step),
                (int)(x_dash + 4 * x_step), (int)(x_dash + 5 * x_step), (int)(x_dash + 6 * x_step)};
        int[] y = {(int)(y0), (int)(y0), (int)(y0 - 10), (int)(y0 + 10), (int)(y0 - 30), (int)(y0 + 30), (int)(y0 - 10), (int)(y0)};

        for (int i = (int)(x0); i < (int)(x0 + 10 * x_dash); i += (int)(2 * x_dash)){
            for (int j = 0; j < y.length - 1; j++){
                int x1 = i + x[j];
                int y1 = y[j];
                int x2 = i + x[j + 1];
                int y2 = y[j + 1];
                g.drawLine(x1, y1, x2, y2);
            }
        }

        g.drawLine((int)(x0 + 10 * x_dash),(int)(y0), (int)(x0 + 11 * x_dash) ,(int)(y0));


    }
}