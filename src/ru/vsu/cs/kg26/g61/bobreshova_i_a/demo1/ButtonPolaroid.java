package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class ButtonPolaroid {

    private double x0;
    private double y0;
    private double w;
    private double h;

    private Color c_base;
    private Color c_line;

    public ButtonPolaroid(double x0, double y0, double w, double h, Color c_base, Color c_line) {
        this.x0 = x0;
        this.y0 = y0;
        this.w = w;
        this.h = h;
        this.c_base = c_base;
        this.c_line = c_line;
    }

    public void drawButtonPolaroid(Graphics2D g, double buttonOffset) {
        AffineTransform oldTransform = g.getTransform();

        g.translate(buttonOffset, -buttonOffset * 0.6);

        g.setStroke(new BasicStroke(1f));
        g.setColor(c_base);

        int[] x = {(int)(x0 - 59 * w / 112), (int)(x0 - 15 * w / 28), (int)(x0 - 15 * w / 28), (int)(x0 - 69 * w / 140), (int)(x0 - 271 * w / 560), (int)(x0 - 271 * w / 560)};
        int[] y = {(int)(y0 - 25 * h / 74), (int)(y0 - 23 * h / 74), (int)(y0 - 9 * h / 37), (int)(y0 - 8 * h / 37), (int)(y0 - 103 * h / 370), (int)(y0 - 25 * h / 74)};

        g.fillPolygon(x, y, x.length);

        g.setColor(c_line);
        g.drawPolygon(x, y, x.length);

        g.drawLine((int)(x0 - 15 * w / 28), (int)(y0 - 23 * h / 74), (int)(x0 - 69 * w / 140), (int)(y0 - 23 * h / 74));

        g.drawLine((int)(x0 - 69 * w / 140), (int)(y0 - 23 * h / 74), (int)(x0 - 69 * w / 140), (int)(y0 - 8 * h / 37));

        g.drawLine((int)(x0 - 69 * w / 140), (int)(y0 - 23 * h / 74), (int)(x0 - 271 * w / 560), (int)(y0 - 25 * h / 74));

        g.setTransform(oldTransform);
    }
}