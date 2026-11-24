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

        window = new Window(470,70,1060,790,
                new Color(225, 202, 202), new Color(124, 81, 68), Color.pink);

        table = new Table(0, 860, getWidth(), (getHeight() - 860),
                470, 860, 1000, 40,
                new Color(119, 119, 119), new Color(190, 190, 195, 40));

        roomDecor = new RoomDecor();

        polaroid = new Polaroid(1000, 1070, 560, 370,
                new Color(50, 50, 50), Color.BLACK, Color.WHITE,
                new Color(99, 155, 228), Color.WHITE, new Color(250, 201, 109));
    }

    public int getWidth(){return (int) width;}
    public int getHeight(){return (int) height;}


    public void drawRoom(Graphics2D g){

        g.setColor(new Color(248, 221, 221));
        g.fillRect(0,0, getWidth(), getHeight());

        window.drawWindow(g);
        table.drawTable(g);
        roomDecor.drawRoomDecor(g);
        polaroid.drawPolaroid(g);

    }

}
