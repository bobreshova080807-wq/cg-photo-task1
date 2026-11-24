package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class RoomDecor {

    private Ropes ropes;
    private Lamps lamps;
    private Pictures pictures;

    public RoomDecor(){

        this.ropes = new Ropes(0, -400, 1500, 500,
                Color.black, new Color(133, 27, 27),180 , 180);

        this.lamps = new Lamps(1000,680,160,150,300,
                new Color(32, 2, 2), new Color(255, 157, 139, 255));

        this.pictures = new Pictures(150, 150, 70, 1570, 100,
                new Color(32, 2, 2), Color.lightGray);

    }

    public void drawRoomDecor(Graphics2D g){

        ropes.drawRopes(g, 0, 0 , 2000, 1300);
        ropes.drawRopes(g, 100, 50, 1800, 1200);
        lamps.drawLamps(g);
        pictures.drawPictures(g);

    }

}