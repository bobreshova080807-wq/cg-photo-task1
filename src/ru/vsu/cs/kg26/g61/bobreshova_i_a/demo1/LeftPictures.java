package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class LeftPictures {

    private Face face;
    private Neck neck;
    private Hand hand;
    private Eyes eyes;
    private Pulse pulse;

    public LeftPictures(){

        this.neck = new Neck(90,120,110,110, Color.black, new Color(188, 9, 9, 205));
        this.face = new Face(310, 120,90,110, 30,15,Color.black);
        this.hand = new Hand(127,320,40,300,Color.black, new Color(188, 9, 9, 205));
        this.eyes = new Eyes(300,330,110,40,
                335,380,475,
                345,340,20,20,
                Color.white, new Color(188, 9, 9, 205), Color.black);
        this.pulse = new Pulse(85, 750, new Color(188, 9, 9, 205));
    }

    public void drawLeftPictures(Graphics2D g){
        neck.drawNeck(g);
        face.drawFace(g);
        hand.drawHand(g);
        eyes.drawEyes(g);
        pulse.drawPulse(g);
    }
}
