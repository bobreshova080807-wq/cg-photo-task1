package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.List;

public class Table {

    private double x_table;
    private double y_table;
    private double w_table;
    private double h_table;

    private double x_ws;
    private double y_ws;
    private double w_ws;
    private double h_ws;


    private Color c_table;
    private Color c_texture;

    private List<TableTexture> tableTextures = new ArrayList<>();


    public Table(double x_table, double y_table, double w_table, double h_table,
                 double x_ws, double y_ws, double w_ws, double h_ws,
                 Color c_table, Color c_texture){

        this.x_table = x_table;
        this.y_table = y_table;
        this.w_table = w_table;
        this.h_table = h_table;

        this.x_ws = x_ws;
        this.y_ws = y_ws;
        this.w_ws = w_ws;
        this.h_ws = h_ws;

        this.c_table = c_table;
        this.c_texture = c_texture;

        generateTableTexture((int)(x_table), (int)(y_table), (int)(w_table), (int)(h_table), c_texture);

    }

    public void drawTable(Graphics2D g) {
        g.setColor(c_table);
        g.fillRect((int)(x_table), (int)(y_table), (int)(w_table), (int)(h_table));

        double dif = 30;

        int[] x = {(int)(x_ws), (int)(x_ws + dif), (int)(x_ws + dif + w_ws), (int)(x_ws + 2 * dif + w_ws)};
        int[] y = {(int)(y_ws), (int)(y_ws - h_ws), (int)(y_ws - h_ws), (int)(y_ws)};
        g.fillPolygon(x, y, x.length);

        for(TableTexture t: tableTextures){
            t.drawTableTexture(g);
        }

    }

    private void generateTableTexture(int x_table, int y_table, int w_table, int h_table, Color c_texture){
        int line = 50;
        for (int i = 0; i < 50; i++) {
            int px = (int)(x_table) + (int)(Math.random() * (w_table - line));
            int py = (int)(y_table) + (int)(Math.random() * (h_table - line));
            int size = 15 + (int)(Math.random() * 30);
            tableTextures.add(new TableTexture(px, py, size, size / 2, c_texture));
        }

        for (int i = 0; i < 40; i++) {
            int px = (int)(x_table) + (int)(Math.random() * (w_table - line));
            int py = (int)(y_table) + (int)(Math.random() * (h_table - line));
            int size = 10 + (int)(Math.random() * 25);
            tableTextures.add(new TableTexture(px, py, size, size / 2, c_texture));
        }
    }
}
