package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Ropes {

    private double x;
    private double y;
    private double w;
    private double h;

    private double startAngle;
    private double arcAngle;

    private Color c1;
    private Color c2;

    public Ropes(double x, double y, double w, double h,
                 Color c1, Color c2, double startAngle, double arcAngle){
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.c1 = c1;
        this.c2 = c2;

        this.startAngle = startAngle;
        this.arcAngle = arcAngle;
    }

    public void drawRopes(Graphics2D g, int clipX, int clipY, int clipW, int clipH) {

        Shape oldClip = g.getClip();

        g.setClip(new Rectangle(clipX, clipY, clipW, clipH));


        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));


        g.setColor(c1);
        g.drawArc((int)(x - w / 2), (int)(y), (int)(w), (int)(h), (int)(startAngle), (int)(arcAngle));
        g.drawArc((int)(x + 4 * w / 15), (int)(y - h / 5), (int)(6 * w / 5), (int)(6 * h / 5), (int)(startAngle), (int)(arcAngle));
        g.drawArc((int)(x + 14 * w / 15), (int)(y - 3 * h / 5), (int)(4 * w / 5), (int)(8 * h / 5), (int)(startAngle), (int)(arcAngle));


        g.setColor(c2);
        g.drawArc((int)(x - w / 15), (int)(y), (int)(w), (int)(h), (int)(startAngle), (int)(arcAngle));
        g.drawArc((int)(x + 2 * w / 3), (int)(y - 2 * h / 5), (int)(4 * w / 5), (int)(7 * h / 5), (int)(startAngle), (int)(arcAngle));


        g.setClip(oldClip);
    }

}