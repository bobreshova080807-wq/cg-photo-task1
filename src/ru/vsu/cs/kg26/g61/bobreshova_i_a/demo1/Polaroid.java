package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Polaroid {

    private double x0;
    private double y0;
    private double w;
    private double h;

    private Color c_base;
    private Color c_line;
    private Color c_polaroid;
    private Color c_blue;
    private Color c_white;
    private Color c_yellow;

    public Polaroid(double x0, double y0, double w, double h,
                        Color c_base, Color c_line, Color c_polaroid, Color c_blue, Color c_white, Color c_yellow){

        this.x0 = x0;
        this.y0= y0;
        this.w = w;
        this.h = h;

        this.c_base = c_base;
        this.c_line = c_line;
        this.c_polaroid = c_polaroid;
        this.c_blue = c_blue;
        this.c_white = c_white;
        this.c_yellow = c_yellow;
    }

    public void drawPolaroid(Graphics2D g){

        g.setColor(c_base);
        g.setStroke(new BasicStroke(1f));

        // Основа
        int[] x_base = {(int)(x0 - w / 2), (int)(x0 - w / 2), (int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28), (int)(x0 - 25 * w / 56), (int)(x0 - 25 * w / 56), (int)(x0 - 3 * w / 7),
                (int)(x0 + 3 * w / 7), (int)(x0 + 25 * w / 56), (int)(x0 + 25 * w / 56), (int)(x0 + 13 * w / 28), (int)(x0 + 13 * w / 28), (int)(x0 + w / 2), (int)(x0 + w / 2)};
        int[] y_base = {(int)(y0), (int)(y0 - 7 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 20 * h / 37), (int)(y0 - 21 * h / 37), (int)(y0 - 36 * h / 37), (int)(y0 - h),
                (int)(y0 - h), (int)(y0 - 36 * h / 37), (int)(y0 - 21 * h / 37), (int)(y0 - 20 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 7 * h / 37), (int)(y0)};
        g.fillPolygon(x_base, y_base, x_base.length);

        g.setColor(c_line);
        g.drawPolygon(x_base, y_base, x_base.length);

        g.drawLine((int)(x0 - 25 * w / 56),(int)(y0 - 14 * h / 37),(int)(x0 + 13 * w / 28),(int)(y0 - 14 * h / 37));
        g.drawLine((int)(x0 - w / 2),(int)(y0 - 7 * h / 37),(int)(x0 + w / 2),(int)(y0 - 7 * h / 37));
        g.drawLine((int)(x0 - 25 * w / 56), (int)(y0 - 36 * h / 37), (int)(x0 + 25 * w / 56), (int)(y0 - 36 * h / 37));

        g.setColor(c_base);

        int[] x_far = {(int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28), (int)(x0 - 29 * w / 56), (int)(x0 - 29 * w / 56)};
        int[] y_far = {(int)(y0 - 14 * h / 37), (int)(y0 - 17 * h / 37), (int)(y0 - 15 * h / 37), (int)(y0 - 14 * h / 37)};
        g.fillPolygon(x_far, y_far, x_far.length);

        int[] x_par = {(int)(x0 - 13 * w / 28), (int)(x0 - 57 * w / 112), (int)(x0 - 59 * w / 112), (int)(x0 - 263 * w / 560), (int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28),
                (int)(x0 - 263 * w / 560), (int)(x0 - 59 * w / 112), (int)(x0 - 59 * w / 112), (int)(x0 - 263 * w / 560), (int)(x0 - 263 * w / 560)};
        int[] y_par = {(int)(y0 - 14 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 69 * h / 185), (int)(y0 - 27 * h / 74),
                (int)(y0 - 25 * h / 74), (int)(y0 - 25 * h / 74), (int)(y0 - 13 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 25 * h / 74)};
        g.fillPolygon(x_par, y_par, x_par.length);

        int[] x_fix = {(int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28), (int)(x0 - 263 * w / 560), (int)(x0 - 271 * w / 560), (int)(x0 - 271 * w / 560),
                (int)(x0 - 69 * w / 140), (int)(x0 - 51 * w / 112), (int)(x0 - 7 * w / 16), (int)(x0 - 13 * w / 28)};
        int[] y_fix = {(int)(y0 - 14 * h / 37), (int)(y0 - 27 * h / 74), (int)(y0 - 25 * h / 74), (int)(y0 - 25 * h / 74), (int)(y0 - 23 * h / 74),
                (int)(y0 - 21 * h / 74), (int)(y0 - 21 * h / 74), (int)(y0 - 14 * h / 37), (int)(y0 - 14 * h / 37)};
        g.fillPolygon(x_fix, y_fix, x_fix.length);

        g.setColor(c_line);

        int[] x_angle = {(int)(x0 - 13 * w / 28), (int)(x0 - 25 * w / 56), (int)(x0 - 25 * w / 56), (int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28), (int)(x0 - 29 * w / 56),
                (int)(x0 - 13 * w / 28), (int)(x0 - 29 * w / 56), (int)(x0 - 29 * w / 56), (int)(x0 - 25 * w / 56), (int)(x0 - 25 * w / 56)};
        int[] y_angle = {(int)(y0 - 20 * h / 37), (int)(y0 - 20 * h / 37), (int)(y0 - 21 * h / 37), (int)(y0 - 20 * h / 37), (int)(y0 - 15 * h / 37), (int)(y0 - 15 * h / 37),
                (int)(y0 - 17 * h / 37), (int)(y0 - 15 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 20 * h / 37)};
        g.drawPolygon(x_angle, y_angle, x_angle.length);

        int[] x_r = {(int)(x0 + 13 * w / 28), (int)(x0 + 25 * w / 56), (int)(x0 + 25 * w / 56), (int)(x0 + 13 * w / 28), (int)(x0 + 13 * w / 28), (int)(x0 + 25 * w / 56)};
        int[] y_r = {(int)(y0 - 20 * h / 37), (int)(y0 - 21 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 20 * h / 37), (int)(y0 - 20 * h / 37)};
        g.drawPolygon(x_r, y_r, x_r.length);

        g.drawPolygon(x_par, y_par, x_par.length);
        g.drawPolygon(x_fix, y_fix, x_fix.length);

        g.drawRect((int)(x0 - 25 * w / 56),(int)(y0 - 3 * h / 37),(int)(25 * w / 28),(int)(h / 37));
        g.fillRect((int)(x0 - 25 * w / 56),(int)(y0 - 2 * h / 37),(int)(25 * w / 28),(int)(2 * h / 37)); //выезд

        int[] x_op = {(int)(x0 - w / 14), (int)(x0 - 9 * h / 112), (int)(x0 + 9 * h / 112), (int)(x0 + w / 14)};
        int[] y_op = {(int)(y0 - 35 * h / 37), (int)(y0 - 45 * h / 37), (int)(y0 - 45 * h / 37), (int)(y0 - 35 * h / 37)};
        g.fillPolygon(x_op, y_op, x_op.length);

        int[] x_op_line_left = {(int)(x0 - 25 * w / 56), (int)(x0 - 27 * w / 56), (int)(x0 - 3 * w / 7), (int)(x0 - 3 * w / 7)};
        int[] y_op_line_left = {(int)(y0 - 36 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - h)};
        g.fillPolygon(x_op_line_left, y_op_line_left, x_op_line_left.length);

        int[] x_op_line_right = {(int)(x0 + 25 * w / 56), (int)(x0 + 27 * w / 56), (int)(x0 + 3 * w / 7), (int)(x0 + 3 * w / 7)};
        int[] y_op_line_right = {(int)(y0 - 36 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - h)};
        g.fillPolygon(x_op_line_right, y_op_line_right, x_op_line_right.length);

        g.setColor(c_base);

        int[] x_op_base_left = {(int)(x0 - 25 * w / 56), (int)(x0 - 27 * w / 56), (int)(x0 - w / 2), (int)(x0 - 13 * w / 28), (int)(x0 - 25 * w / 56)};
        int[] y_op_base_left = {(int)(y0 - 36 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 35 * h / 37), (int)(y0 - 35 * h / 37)};
        g.fillPolygon(x_op_base_left, y_op_base_left, x_op_base_left.length);

        int[] x_op_base_right = {(int)(x0 + 25 * w / 56), (int)(x0 + 27 * w / 56), (int)(x0 + w / 2), (int)(x0 + 13 * w / 28), (int)(x0 + 25 * w / 56)};
        int[] y_op_base_right = {(int)(y0 - 36 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 46 * h / 37), (int)(y0 - 35 * h / 37), (int)(y0 - 35 * h / 37)};
        g.fillPolygon(x_op_base_right, y_op_base_right, x_op_base_right.length);

        g.setColor(c_line);
        g.drawPolygon(x_op_base_left, y_op_base_left, x_op_base_left.length);
        g.drawPolygon(x_op_base_right, y_op_base_right, x_op_base_right.length);

        g.setColor(c_base);
        g.fillRect((int)(x0 - 29 * w / 56), (int)(y0 - 61 * h / 37), (int)(29 * w / 28), (int)(18 * h / 37));//крышка

        g.setColor(c_line);
        g.drawRect((int)(x0 - 29 * w / 56), (int)(y0 - 61 * h / 37), (int)(29 * w / 28), (int)(18 * h / 37));

        g.fillOval((int)(x0 - w / 8), (int)(y0 - 65 * h / 74), (int)(w / 4),(int)(14 * h / 37)); //камера
        g.fillRect((int)(x0 + w / 4), (int)(y0 - 35 * h / 37), (int)(5 * w / 28),(int)(10 * h / 37)); //просмотр
        g.fillRect((int)(x0 + w / 4), (int)(y0 - 22 * h / 37), (int)(5 * w / 56), (int)(5 * h / 37)); //зернистость

        g.drawRect((int)(x0 - w / 14), (int)(y0 - 17 * h / 37), (int)(w / 7), (int)(2 * h / 37)); //под камерой стрелочки
        g.fillRect((int)(x0 - w / 112), (int)(y0 - 35 * h / 74), (int)(w / 56), (int)(5 * h / 74));

        g.drawRect((int)(x0 - 3 * w / 7), (int)(y0 - 17 * h / 37), (int)(15 * w / 56), (int)(h / 37)); //бегунок под надписью
        g.fillRect((int)(x0 - 11 * w / 28), (int)(y0 - 35 * h / 74), (int)(w / 56), (int)(2 * h / 37));

        g.fillRect((int)(x0 - 13 * w / 28),(int)(y0 - 59 * h / 37), (int)(13 * w / 14), (int)(13 * h / 37)); //на крышке

        g.setColor(c_polaroid);
        g.setFont(new Font("Arial", Font.PLAIN, 40));
        g.drawString("Polaroid", (int)(x0 - 47 * w / 112), (int)(y0 - 53 * h / 37));

        g.setColor(c_blue);
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.drawString("close up", (int)(x0 - 45 * w / 112), (int)(y0 - 27 * h / 37));

        g.setColor(c_white);
        g.setFont(new Font("Arial", Font.PLAIN, 25));
        g.drawString("6 3 6", (int)(x0 - 37 * w / 112), (int)(y0 - 30 * h / 37));

        g.drawLine((int)(x0 - 5 * w / 14),775,(int)(x0 - 3 * w / 14),(int)(y0 - 59 * h / 74));

        g.setColor(c_yellow);
        g.fillRect((int)(x0 + 3 * w / 28),480,(int)(5 * w / 14),(int)(y0 - 94 * h / 37)); //вспышка
    }
}