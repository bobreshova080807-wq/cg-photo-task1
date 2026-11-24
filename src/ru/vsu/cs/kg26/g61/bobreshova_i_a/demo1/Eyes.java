package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Eyes {
    private double x_eye;
    private double y_eye;
    private double w_eye;
    private double h_eye;

    private List<Vessels> vessels = new ArrayList<>();
    private List<Tears> tears = new ArrayList<>();

    private double x_e_red_l;
    private double x_e_red_r;
    private double y_e_red;

    private double x_pupils;
    private double y_pupils;
    private double w_pupils;
    private double h_pupils;

    private Color c_eye;
    private Color c_red;
    private Color c_line;

    private static final Random rnd = new Random();

    public Eyes(double x_eye, double y_eye, double w_eye, double h_eye,
                double x_e_red_l, double x_e_red_r, double y_e_red,
                double x_pupils, double y_pupils, double w_pupils, double h_pupils,
                Color c_eye, Color c_red, Color c_line) {

        this.x_eye = x_eye;
        this.y_eye = y_eye;
        this.w_eye = w_eye;
        this.h_eye = h_eye;

        this.x_e_red_l = x_e_red_l;
        this.x_e_red_r = x_e_red_r;
        this.y_e_red = y_e_red;

        this.x_pupils = x_pupils;
        this.y_pupils = y_pupils;
        this.w_pupils = w_pupils;
        this.h_pupils = h_pupils;

        this.c_eye = c_eye;
        this.c_red = c_red;
        this.c_line = c_line;

        generateVessels((int)(x_e_red_l), (int)(x_e_red_r), (int)(y_e_red), c_red);
        generateTears((int)(x_eye), (int)(y_eye), (int)(w_eye), (int)(h_eye), c_red);

    }

    public void drawEyes(Graphics2D g){

        double dif_y = 125;

        g.setColor(c_eye); //глаза

        for(int y = (int)(y_eye); y < (int)(y_eye + 3 * dif_y); y += (int)(dif_y)){
            g.fillOval((int)(x_eye), y, (int)(w_eye), (int)(h_eye));
        }

        for (Vessels v: vessels){
            v.drawVessels(g);
        }

        for (Tears t: tears){
            t.drawTears(g);
        }


        g.setColor(c_line);

        for (int y = (int)(y_pupils); y < (int)(y_eye + 3 * dif_y); y += (int)(dif_y)){
            g.fillOval((int)(x_pupils),y,(int)(w_pupils),(int)(h_pupils));
        }

        g.setStroke(new BasicStroke(4f));

        //верхний глаз
        Arc2D.Double arc1 = new Arc2D.Double((int)(x_eye), (int)(y_eye - h_eye / 4), (int)(w_eye), (int)(3 * h_eye / 2),0,180, Arc2D.CHORD);
        g.fill(arc1);

        g.drawArc((int)(x_eye + w_eye / 20), (int)(y_eye + 5 * h_eye / 8), (int)(9 * w_eye / 10), (int)(h_eye / 2),180,180);
        g.drawArc((int)(x_eye + w_eye / 10), (int)(y_eye + 9 * h_eye / 8), (int)(4 * w_eye / 5), (int)(h_eye / 8),180,180);


        //средний глаз
        g.drawArc((int)(x_eye), (int)(y_eye + dif_y), (int)(w_eye), (int)(h_eye),0,180);
        g.drawArc((int)(x_eye + w_eye / 10), (int)(y_eye + dif_y - h_eye / 4), (int)(4 * w_eye / 5), (int)(h_eye / 4),0,180);

        g.drawArc((int)(x_eye + w_eye / 10), (int)(y_eye + dif_y + 3 * h_eye / 4), (int)(4 * w_eye / 5), (int)(h_eye / 5),180,180);
        g.drawArc((int)(x_eye + w_eye / 5), (int)(y_eye + dif_y + 9 * h_eye / 8), (int)(3 * w_eye/ 5), (int)(3 * h_eye / 40),180,180);


        //нижний глаз
        g.drawArc((int)(x_eye), (int)(y_eye + 2 * dif_y), (int)(w_eye), (int)(h_eye),0,180);
        g.drawArc((int)(x_eye + w_eye / 10), (int)(y_eye + 2 * dif_y + 7 * h_eye / 8), (int)(4 * w_eye / 5), (int)(h_eye / 5),0,180);
        g.drawArc((int)(x_eye + w_eye / 5), (int)(y_eye + 2 * dif_y + h_eye), (int)(3 * w_eye / 5), (int)(h_eye / 5),0,180);

    }

    private void generateVessels(int x_e_red_l, int x_e_red_r, int y_e_red, Color c_red) {
        double dif_y = 125;

        for (int i = 0; i < 8; i++) {
            int offsetX1 = rnd.nextInt(21) - 10;
            int offsetY1 = rnd.nextInt(21) - 10;
            int offsetX2 = rnd.nextInt(21) - 10;
            int offsetY2 = rnd.nextInt(21) - 10;

            int x1 = (int)(x_e_red_r + 5) + offsetX1;
            int y1 = (int)(y_e_red + 5) + offsetY1;
            int x2 = (int)(x_e_red_r - 5) + offsetX2;
            int y2 = (int)(y_e_red - 5) + offsetY2;

            if (x1 >= (int)(x_eye) && x1 <= (int)(x_eye + w_eye) &&
                    y1 >= (int)(y_eye + dif_y) && y1 <= (int)(y_eye + dif_y + h_eye) &&
                    x2 >= (int)(x_eye) && x2 <= (int)(x_eye + w_eye) &&
                    y2 >= (int)(y_eye + dif_y) && y2 <= (int)(y_eye + dif_y + h_eye)) {
                vessels.add(new Vessels(x1, y1, x2, y2, c_red));
            }
        }

        for (int i = 0; i < 9; i++) {
            int offsetX1 = rnd.nextInt(21) - 10;
            int offsetY1 = rnd.nextInt(21) - 10;
            int offsetX2 = rnd.nextInt(21) - 10;
            int offsetY2 = rnd.nextInt(21) - 10;

            int x1 = (int)(x_e_red_l + 5) + offsetX1;
            int y1 = (int)(y_e_red + 5) + offsetY1;
            int x2 = (int)(x_e_red_l - 5) + offsetX2;
            int y2 = (int)(y_e_red - 5) + offsetY2;

            if (x1 >= (int)(x_eye) && x1 <= (int)(x_eye + w_eye) &&
                    y1 >= (int)(y_eye + dif_y) && y1 <= (int)(y_eye + dif_y + h_eye) &&
                    x2 >= (int)(x_eye) && x2 <= (int)(x_eye + w_eye) &&
                    y2 >= (int)(y_eye + dif_y) && y2 <= (int)(y_eye + dif_y + h_eye)) {

                vessels.add(new Vessels(x1, y1, x2, y2, c_red));
            }
        }
    }

    private void generateTears(double x_eye, double y_eye, double w_eye, double h_eye, Color c_red){
        int tearsCount = 20;
        double dif_y = 125;

        int minX = (int) x_eye;
        int maxX = (int) (x_eye + w_eye);
        int minY = (int) (y_eye + 11 * dif_y / 5);
        int maxY = (int) (y_eye + 11 * dif_y / 5 + 10);

        for (int i = 0; i < tearsCount; i++) {

            int x = (int)(x_eye + 5)+ rnd.nextInt(80);
            int y = (int)(y_eye + 11 * dif_y / 5) + rnd.nextInt(6);

            int w = 8 + rnd.nextInt(8);
            int h = 8 + rnd.nextInt(8);

            if (rnd.nextDouble() < 0.3) {
                h += 4;
            }
            if (x >= minX && x + w <= maxX && y >= minY && y + h <= maxY + 10)
                tears.add(new Tears(x, y, w, h, c_red));
        }

        int ax = (int)(x_eye) + rnd.nextInt(10);
        int ay = (int)(y_eye + 2 * dif_y + h_eye) + rnd.nextInt(5);
        tears.add(new Tears(ax, ay, 10, 10, c_red));
    }

}
