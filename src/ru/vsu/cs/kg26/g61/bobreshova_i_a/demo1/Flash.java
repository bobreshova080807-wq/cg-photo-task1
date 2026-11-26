package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.MultipleGradientPaint;

public class Flash {

    private double cx, cy;
    private double maxRadius;

    public Flash(double cx, double cy, double maxRadius) {
        this.cx = cx;
        this.cy = cy;
        this.maxRadius = maxRadius;
    }

    public void draw(Graphics2D g, double progress) {
        if (progress <= 0.0) return;

        int currentRadius = (int) (maxRadius * progress);
        if (currentRadius <= 0) return;

        Composite oldComposite = g.getComposite();
        Paint oldPaint = g.getPaint();

        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) progress));

        Color coreColor = new Color(255, 255, 255, 255);
        Color glowColor = new Color(255, 255, 200, (int) (220 * progress));
        Color outerColor = new Color(255, 255, 200, 0);

        RadialGradientPaint rgp = new RadialGradientPaint(
                (float) cx, (float) cy, currentRadius,
                new float[]{0.0f, 0.3f, 1.0f},
                new Color[]{coreColor, glowColor, outerColor},
                MultipleGradientPaint.CycleMethod.NO_CYCLE
        );

        g.setPaint(rgp);
        g.fillOval((int) (cx - currentRadius), (int) (cy - currentRadius),
                currentRadius * 2, currentRadius * 2);


        if (progress > 0.7) {
            g.setColor(new Color(255, 255, 255, (int) (200 * progress)));
            g.setStroke(new BasicStroke(2f));
            int numRays = 12;
            int rayLength = (int) (currentRadius * 1.2);

            for (int i = 0; i < numRays; i++) {
                double angle = (i * 2 * Math.PI) / numRays;
                int len = (i % 2 == 0) ? rayLength : rayLength / 2;
                int x2 = (int) (cx + len * Math.cos(angle));
                int y2 = (int) (cy + len * Math.sin(angle));
                g.drawLine((int) cx, (int) cy, x2, y2);
            }
        }

        g.setComposite(oldComposite);
        g.setPaint(oldPaint);
    }
}