package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class DrawPanel extends JPanel {
    @Override
    public void paint(Graphics gr) {
        Graphics2D g = (Graphics2D)gr;
        super.paint(g);

        drawBackground(g, getWidth(),getHeight(), new Color(248, 221, 221),
                new Color(119, 119, 119),new Color(80, 42, 0),  Color.pink);



        //drawWindowCrossbars(g, getHeight(), new Color(80, 42, 0));

        //drawPolaroid(g);


    }


    public static void drawBackground(Graphics2D g, int w, int h, Color c1,Color c2,Color c3, Color c4){
        g.setColor(c1);
        g.fillRect(0,0, w, h);

        g.setColor(c3);
        g.fillRect(500,100,1000,h);

        g.setColor(c4);
        g.fillRect(520,120,960,h);

        g.setColor(c2);
        g.fillRect(0, (int) (0.7*h), w, h);
    }

    public static void drawWindowCrossbars(Graphics2D g, int h, Color c){
        g.setColor(c);
        g.fillRect(680, 100, 20, (int) (0.7*h)-100);
        g.fillRect(1300,100,20,(int) (0.7*h)-100);
        g.fillRect(990,100,20,(int) (0.7*h)-100);
    }

    public static void drawPolaroid(Graphics2D g){
        g.setColor(Color.darkGray);

        g.fillRect(750, 710, 500,220); //основной

        GeneralPath trapezoid0 = new GeneralPath(); //верхняя
        trapezoid0.moveTo(750,710);
        trapezoid0.lineTo(760,700);
        trapezoid0.lineTo(1240,700);
        trapezoid0.lineTo(1250,710);
        trapezoid0.closePath();

        g.fill(trapezoid0);

        g.setColor(Color.PINK);
        g.fillRect(960,710,80,10); //розовый

        GeneralPath trapezoid1 = new GeneralPath(); //нижняя
        trapezoid1.moveTo(740,930);
        trapezoid1.lineTo(1260,930);
        trapezoid1.lineTo(1280,1000);
        trapezoid1.lineTo(720,1000);
        trapezoid1.closePath();

        g.setColor(Color.darkGray);
        g.fill(trapezoid1);

        g.fillRect(720,1000,560,70); //нижний

        g.setColor(Color.black);
        g.drawLine(720,1000,1280,1000); //2 линии внизу

        g.drawRect(750-1,1040,500+1,10);

        g.fillRect(750,1050,500,20); //выезд

        g.setColor(Color.darkGray);



        GeneralPath sideRight = new GeneralPath(); // правая боковина
        sideRight.moveTo(1250,930);
        sideRight.lineTo(1260,930);
        sideRight.lineTo(1260,870);
        sideRight.lineTo(1250,860);
        sideRight.closePath();

        g.fill(sideRight);


        GeneralPath left = new GeneralPath(); //вся левая частичка
        left.moveTo(750,930);
        left.lineTo(750,860);
        left.lineTo(740,870);
        left.lineTo(740,900);
        left.lineTo(710,920);
        left.lineTo(710,930);
        left.lineTo(715,930);
        left.lineTo(705,940);
        left.lineTo(705,945);
        left.lineTo(700,955);
        left.lineTo(700,980);
        left.lineTo(724,990);
        left.lineTo(730,965);
        left.lineTo(745,965);
        left.lineTo(755,930);
        left.closePath();

        g.fill(left);


        g.setColor(Color.black);

        g.drawLine(750,930,1260,930);


        GeneralPath path0 = new GeneralPath();//сапог
        path0.moveTo(750,930);
        path0.lineTo(750,870);
        path0.lineTo(740,870);
        path0.lineTo(740,920);
        path0.lineTo(710,920);
        path0.lineTo(710,930);
        path0.closePath();

        g.draw(path0);

        GeneralPath path1 = new GeneralPath();//ACEFGB
        path1.moveTo(715,930);
        path1.lineTo(705,940);
        path1.lineTo(705,945);
        path1.lineTo(737,945);
        path1.lineTo(740,935);
        path1.lineTo(740,930);
        path1.closePath();

        g.draw(path1);

        g.drawLine(705,940,737,940);//CD
        g.drawLine(737,940,737,945);//DF
        g.drawLine(740,930,737,940);//BD

        GeneralPath path2 = new GeneralPath();//ENXYOH
        path2.moveTo(705,945);
        path2.lineTo(700,955);
        path2.lineTo(700,980);
        path2.lineTo(724,990);
        path2.lineTo(724,955);
        path2.lineTo(729,945);
        path2.closePath();

        g.draw(path2);

        g.drawLine(700,955,724,955);//ON
        g.drawLine(724,990,730,965);//YZ

        GeneralPath path3 = new GeneralPath(); //BIWPMHFG
        path3.moveTo(740,930);
        path3.lineTo(755,930);
        path3.lineTo(745,965);
        path3.lineTo(724,965);
        path3.lineTo(729,955);
        path3.lineTo(729,945);
        path3.lineTo(737,945);
        path3.lineTo(740,935);
        path3.closePath();

        g.draw(path3);





        g.drawRect(1250,870,10,60);
        g.drawLine(1250,870,1250,860); // правый контур у боковины


        GeneralPath trapezoid2 = new GeneralPath(); //черная сверху
        trapezoid2.moveTo(960,720);
        trapezoid2.lineTo(955,620);
        trapezoid2.lineTo(1045,620);
        trapezoid2.lineTo(1040,720);
        trapezoid2.closePath();

        g.fill(trapezoid2);

        GeneralPath trapezoidLeft = new GeneralPath(); //левая черная
        trapezoidLeft.moveTo(750,710);
        trapezoidLeft.lineTo(730,610);
        trapezoidLeft.lineTo(760,610);
        trapezoidLeft.lineTo(760,700);
        trapezoidLeft.closePath();

        g.fill(trapezoidLeft);

        GeneralPath trapezoidRight = new GeneralPath(); //правая черная
        trapezoidRight.moveTo(1250,710);
        trapezoidRight.lineTo(1270,610);
        trapezoidRight.lineTo(1240,610);
        trapezoidRight.lineTo(1240,700);
        trapezoidRight.closePath();

        g.fill(trapezoidRight);

        g.setColor(Color.darkGray);

        GeneralPath leftGrey = new GeneralPath(); //серая левая
        leftGrey.moveTo(750,710);
        leftGrey.lineTo(730,610);
        leftGrey.lineTo(720,610);
        leftGrey.lineTo(740,720);
        leftGrey.lineTo(750,720);
        leftGrey.closePath();

        g.fill(leftGrey);

        GeneralPath rightGrey = new GeneralPath(); //серая правая
        rightGrey.moveTo(1250,710);
        rightGrey.lineTo(1270,610);
        rightGrey.lineTo(1280,610);
        rightGrey.lineTo(1260,720);
        rightGrey.lineTo(1250,720);
        rightGrey.closePath();

        g.fill(rightGrey);




        // g.drawLine(750,710,730,610);
        // g.drawLine(1250,710,1270,610);

        g.setColor(Color.darkGray);

        g.fillRect(710,460, 580,180);//открывашка

        g.setColor(Color.black);

        g.fillOval(930, 760, 140,140); //камера

        g.fillRect(1140,720,100,100); //просмотр

        g.fillRect(740,480,520,130); //на открывашке

        g.setColor(Color.orange);
        g.fillRect(1060,480,200,130); //вспышка

    }

}