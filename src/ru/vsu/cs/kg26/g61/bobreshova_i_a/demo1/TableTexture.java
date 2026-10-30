package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class TableTexture {
    private double x_table;
    private double y_table;
    private double w_table;
    private double h_table;

    private Color c_texture;


    public TableTexture(double x_table, double y_table, double w_table, double h_table, Color c_texture){

        this.x_table = x_table;
        this.y_table = y_table;
        this.w_table = w_table;
        this.h_table = h_table;
        this.c_texture = c_texture;

    }

    public void drawTableTexture(Graphics2D g){
        g.setColor(c_texture);
        g.fillOval((int)(x_table), (int)(y_table), (int)(w_table), (int)(h_table));
    }
}
