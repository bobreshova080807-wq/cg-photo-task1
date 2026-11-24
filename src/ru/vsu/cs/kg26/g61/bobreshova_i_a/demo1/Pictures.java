package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Pictures {

    private double w_f;
    private double h_f;

    private double x_f_left;
    private double x_f_right;
    private double y_f;

    private Color c_frame;
    private Color c_image;

    private LeftPictures leftPictures;
    private RightPictures rightPictures;


    public Pictures(double w_f, double h_f,
                    double x_f_left, double x_f_right, double y_f,
                    Color c_frame, Color c_image){
        this.w_f = w_f;
        this.h_f = h_f;

        this.x_f_left = x_f_left;
        this.x_f_right = x_f_right;
        this.y_f = y_f;

        this.c_frame = c_frame;
        this.c_image = c_image;

        this.leftPictures = new LeftPictures();
        this.rightPictures = new RightPictures(1580,110,130,130,
                new Color(135, 97, 78), new Color(179, 137, 109), new Color(67, 33, 1),
                Color.black, new Color(188, 9, 9, 205), new Color(239, 231, 231));

    }


    public void drawPictures(Graphics2D g){

        g.setColor(c_frame);

        double dif_x = 210; double dif_y = 185;

        for (int x = (int)(x_f_left); x <= (int)(x_f_left + dif_x); x += dif_x){
            g.fillRect(x, (int)(y_f), (int)(w_f), (int)(h_f)); // 2 квадрата слева
        }

        g.fillRect((int)(x_f_left),(int)(y_f + 4 * h_f / 3),(int)(w_f),(int)(7 * h_f / 3)); //высокая слева

        for (int y = (int)(y_f + 4 * h_f / 3); y <= (int)(y_f + 13 * h_f / 15 + 2 * dif_y); y += (int)(25 * dif_y / 37)){ //глаза
            g.fillRect((int)(x_f_left + dif_x), y, (int)(w_f), (int)(2 * h_f / 3));
        }

        g.fillRect((int)(x_f_left), (int)(y_f + 3 * h_f / 10 + 3 * dif_y), (int)(w_f + dif_x),(int)(2 * h_f / 3)); //пульс

        for (int x = (int)(x_f_right); x <= (int)(x_f_right + dif_x); x += dif_x){ // все справа
            int k = 1;
            while (k <= 2){
                for (int y = (int)(y_f); y <= (int)(y_f + 3 * h_f / 10 + 3 * dif_y); y += dif_y){
                    g.fillRect(x, y, (int)(w_f),(int)(h_f));
                    k += 1;
                }
            }
        }


        g.setColor(c_image);

        double dif = 10;

        for (int x = (int)(x_f_left + dif); x <= (x_f_left + dif_x + dif); x += dif_x){
            g.fillRect(x, (int)(y_f + dif), (int)(w_f - 2 * dif), (int)(h_f - 2 * dif)); // 2 квадрата слева
        }

        g.fillRect((int)(x_f_left + dif),(int)(y_f + 4 * h_f / 3 + dif),(int)(w_f - 2 * dif),(int)(7 * h_f / 3 - 2 * dif)); //высокая слева

        for (int y = (int)(y_f + 4 * h_f / 3 + dif); y <= (y_f + 13 * h_f / 15 + 2 * dif_y + dif); y += (int)(25 * dif_y / 37)){ //глаза
            g.fillRect((int)(x_f_left + dif_x + dif), y, (int)(w_f - 2 * dif), (int)(2 * h_f / 3 - 2 * dif));
        }

        g.fillRect((int)(x_f_left + dif), (int)(y_f + 3 * h_f / 10 + 3 * dif_y + dif), (int)(w_f + dif_x - 2 * dif),(int)(2 * h_f / 3 - 2 * dif)); //пульс

        for (int x = (int)(x_f_right + dif); x <= (x_f_right + dif_x + dif); x += dif_x){ // все справа
            int k = 1;
            while (k <= 2){
                for (int y = (int)(y_f + dif); y <= (y_f + 3 * h_f / 10 + 3 * dif_y + dif); y += dif_y){
                    g.fillRect(x, y, (int)(w_f - 2 * dif),(int)(h_f - 2 * dif));
                    k += 1;
                }
            }
        }

        leftPictures.drawLeftPictures(g);
        rightPictures.drawRightPictures(g);

    }
}
