package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Room implements Updatable{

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
                Color.darkGray, Color.black, Color.lightGray, new Color(131, 172, 234), Color.white, new Color(250, 201, 109),
                new Color(67, 67, 67),
                new Color(117, 11, 11));

    }


    public int getWidth(){return (int) width;}
    public int getHeight(){return (int) height;}


    public void drawRoom(Graphics2D g){

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(248, 221, 221));
        g.fillRect(0,0, getWidth(), getHeight());

        window.drawWindow(g); //сделано
        table.drawTable(g); //сделано
        roomDecor.drawRoomDecor(g); //сделано
        polaroid.drawPolaroid(g);//только вспышка

    }

    public void update(double dt) {
        window.update(dt);
        polaroid.update(dt);
    }
}

