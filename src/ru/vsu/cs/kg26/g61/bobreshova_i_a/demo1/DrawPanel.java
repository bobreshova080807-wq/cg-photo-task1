package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {
    @Override
    public void paint(Graphics gr) {
        Graphics2D g = (Graphics2D)gr;
        super.paint(g);
        drawSun(g, getWidth() / 2, getHeight() / 2, 70, 100, 30, Color.ORANGE);
    }

    public static void drawSun(Graphics2D g, int x, int y, int r, int l, int k, Color c){
        g.setColor(c);
        g.fillOval(x - r, y - r, 2 * r, 2 * r);

        double da = Math.PI * 2 / k;
        for (int i = 0; i < k; i++){
            double a = da * i;
            double x1 = x + r * Math.cos(a);
            double y1 = y + r * Math.sin(a);
            double x2 = x + (r + l) * Math.cos(a);
            double y2 = y + (r + l) * Math.sin(a);
            g.drawLine((int)x1, (int)y1, (int)x2, (int)y2);
        }
    }
}