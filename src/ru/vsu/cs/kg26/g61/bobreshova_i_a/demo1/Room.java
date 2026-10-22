package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Room{

    private double width;
    private double height;

    private Window window;

    private Table table;

    private RoomDecor roomDecor;

    private Polaroid polaroid;


    public Room(double width, double height){
        this.width = width;
        this.height = height;

    }

    public int getWidth(){return (int) width;}
    public int getHeight(){return (int) height;}


    public void drawRoom(Graphics2D g){

        g.setColor(new Color(248, 221, 221));
        g.fillRect(0,0, getWidth(), getHeight());


    }

}
