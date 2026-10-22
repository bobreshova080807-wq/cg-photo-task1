package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private Room room;

    public DrawPanel() {
        room = new Room(2000, 1300);
    }

    @Override
    public void paint(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        super.paint(g);

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        room.drawRoom(g);
    }
}

//        drawBackground(g, getWidth(),getHeight(), new Color(248, 221, 221),
//                new Color(119, 119, 119), new Color(124, 81, 68),  Color.pink);
//
//
//        drawClouds(g,new Color(239, 229, 229, 239));
//
//        drawWindowCrossbars(g, new Color(124, 81, 68));
//
//        drawPictures(g, new Color(44, 23, 1),Color.lightGray);
//
//        drawButton(g, Color.darkGray, Color.black);
//
//        drawPhoto(g);
//
//        lowerPartPolaroid(g);
//
//        Polaroid(g);
//
//
//    }
//
//    public static void drawBackground(Graphics2D g, int w, int h, Color c1,Color c2,Color c3, Color c4){
//        g.setColor(c1);
//        g.fillRect(0,0, w, h);
//
//        g.setColor(c3);
//        g.fillRect(500,100,1000,h);
//
//        g.setColor(c4);
//        g.fillRect(520,120,960,680);
//
//        g.setColor(c2);
//        g.fillRect(0, 860, w, h);
//
//        GeneralPath windowsill = new GeneralPath();
//        windowsill.moveTo(470,860);
//        windowsill.lineTo(500,820);
//        windowsill.lineTo(1500,820);
//        windowsill.lineTo(1530,860);
//
//        windowsill.closePath();
//        g.fill(windowsill);
//    }
//
//    public static void drawWindowCrossbars(Graphics2D g, Color c){
//        g.setColor(c);
//        g.fillRect(680, 100, 20, 720);
//        g.fillRect(1300,100,20,720);
//        g.fillRect(990,100,20,720);
//    }
//
//    public static void drawPictures(Graphics2D g, Color c1, Color c2){
//        g.setColor(c1);
//
//        g.fillRect(70,100,150,150);
//        g.fillRect(280,100,150,150); //2 слева квадратных фото
//
//        g.fillRect(70,300,150,350);//высокая слева
//
//        g.fillRect(280,300,150,100);
//        g.fillRect(280,425,150,100); //глаза
//        g.fillRect(280,550,150,100);
//
//        g.fillRect(70, 700, 360,100);//пульс
//
//        g.fillRect(1570,100,150,150);
//        g.fillRect(1570,285,150,150);
//        g.fillRect(1570,465,150,150);
//        g.fillRect(1570,650,150,150); //справа все
//        g.fillRect(1780,100,150,150);
//        g.fillRect(1780,285,150,150);
//        g.fillRect(1780,465,150,150);
//        g.fillRect(1780,650,150,150);
//
//        g.setColor(c2);
//
//        g.fillRect(80,110,130,130);
//        g.fillRect(290,110,130,130); //2 слева квадратных фото
//
//        g.fillRect(80,310,130,330); //высокая слева
//
//        g.fillRect(290,310,130,80);
//        g.fillRect(290,435,130,80); //глаза
//        g.fillRect(290,560,130,80);
//
//        g.fillRect(80, 710, 340,80);//пульс
//
//        g.fillRect(1580,110,130,130);
//        g.fillRect(1580,295,130,130);
//        g.fillRect(1580,475,130,130);
//        g.fillRect(1580,660,130,130); //справа все
//        g.fillRect(1790,110,130,130);
//        g.fillRect(1790,295,130,130);
//        g.fillRect(1790,475,130,130);
//        g.fillRect(1790,660,130,130);
//
//        // ГЛАЗА ******
//
//        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//
//        g.setColor(Color.white);
//
//        g.fillOval(300,330,110,40); //верхний глаз
//        g.fillOval(300,455,110,40); //средний глаз
//        g.fillOval(300,580,110,40); //нижний глаз
//
//
//        g.setStroke(new BasicStroke(2f));
//        g.setColor(new Color(188, 9, 9, 205)); //сосуды
//
//        g.drawLine(390,490, 385,480);
//        g.drawLine(385,480, 375,475);
//        g.drawLine(385,480, 375,480);
//        g.drawLine(385,480, 390,470);
//        g.drawLine(390,470, 380,470);
//        g.drawLine(375,480, 365,470);
//        g.drawLine(375,480, 365,485);
//        g.drawLine(390,470, 393,465);
//
//        g.drawLine(320,490, 325,480);
//        g.drawLine(320,480, 335,475);
//        g.drawLine(335,480, 335,480);
//        g.drawLine(345,480, 330,470);
//        g.drawLine(320,470, 340,470);
//        g.drawLine(335,480, 345,470);
//        g.drawLine(345,480, 335,485);
//        g.drawLine(320,470, 343,465);
//        g.drawLine(320,470, 310,475);
//
//
//
//        g.fillOval(310,605,15,15);
//        g.fillOval(320,610,10,10);
//        g.fillOval(330,610,10,10);
//        g.fillOval(340,605,15,15);
//        g.fillOval(350,610,10,10);
//        g.fillOval(360,610,10,10);
//        g.fillOval(370,605,15,15);
//        g.fillOval(380,610,10,10);
//        g.fillOval(390,610,10,10);
//        g.fillOval(315,615,15,15);
//        g.fillOval(325,610,15,10);
//        g.fillOval(335,615,10,10);
//        g.fillOval(345,600,15,15);
//        g.fillOval(355,610,10,10);
//        g.fillOval(365,600,15,15);
//        g.fillOval(375,605,15,15);
//        g.fillOval(385,610,10,15);
//        g.fillOval(395,605,10,10);
//        g.fillOval(365,615,10,10);
//
//        g.fillOval(305,625,10,10);
//
//
//        g.setColor(Color.BLACK);
//
//
//        //ЦВЕТЫ ПАЛКИ ****
//
//        g.drawLine(143,487,143,403);
//        g.drawLine(143,487,150,405);
//        g.drawLine(143,403,150,350);
//        g.drawLine(150,405,150,350);
//        g.drawLine(143,487,156,527);
//        g.drawLine(143,487,129,520);
//        g.drawLine(156,527,143,539);
//        g.drawLine(129,520,143,539);
//
//
//        g.fillOval(345,340,20,20); //верхний глаз
//        g.fillOval(350,470,10,10); //средний глаз
//        g.fillOval(345,590,20,20); //нижний глаз
//
//
//        g.setStroke(new BasicStroke(4f));
//
//        Arc2D.Double arc1 = new Arc2D.Double(300,320,110,60,0,180, Arc2D.CHORD);//верхний глаз
//        g.fill(arc1);
//
//        g.drawArc(305,355,100,20,180,180);
//        g.drawArc(310,377,90,5,180,180);
//
//
//        g.drawArc(300,455,110,40,0,180);//средний глаз
//        g.drawArc(310,445,90,10,0,180);
//
//
//        g.drawArc(310,485,90,7,180,180);
//        g.drawArc(320,500,70,3,180,180);
//
//
//        g.drawArc(300,580,110,40,0,180);//нижний глаз
//        g.drawArc(310,615,90,7,0,180);
//        g.drawArc(320,620,70,7,0,180);
//
//        //ПУЛЬС ****
//
//        g.setStroke(new BasicStroke(2f));
//        g.setColor(new Color(188, 9, 9, 205));
//
//        GeneralPath pulse = new GeneralPath();
//        pulse.moveTo(80,750);
//        pulse.lineTo(110,750);
//        pulse.lineTo(115,740);
//        pulse.lineTo(120,760);
//        pulse.lineTo(125,720);
//        pulse.lineTo(130,780);
//        pulse.lineTo(135,740);
//        pulse.lineTo(140,750);
//
//        pulse.lineTo(165,750);
//        pulse.lineTo(170,750);
//        pulse.lineTo(175,740);
//        pulse.lineTo(180,760);
//        pulse.lineTo(185,720);
//        pulse.lineTo(190,780);
//        pulse.lineTo(195,740);
//        pulse.lineTo(200,750);
//
//        pulse.lineTo(225,750);
//        pulse.lineTo(230,750);
//        pulse.lineTo(235,740);
//        pulse.lineTo(240,760);
//        pulse.lineTo(245,720);
//        pulse.lineTo(250,780);
//        pulse.lineTo(255,740);
//        pulse.lineTo(260,750);
//
//        pulse.lineTo(285,750);
//        pulse.lineTo(290,750);
//        pulse.lineTo(295,740);
//        pulse.lineTo(300,760);
//        pulse.lineTo(305,720);
//        pulse.lineTo(310,780);
//        pulse.lineTo(315,740);
//        pulse.lineTo(320,750);
//
//        pulse.lineTo(345,750);
//        pulse.lineTo(350,750);
//        pulse.lineTo(355,740);
//        pulse.lineTo(360,760);
//        pulse.lineTo(365,720);
//        pulse.lineTo(370,780);
//        pulse.lineTo(375,740);
//        pulse.lineTo(380,750);
//
//        pulse.lineTo(420,750);
//
//
//        pulse.closePath();
//        g.draw(pulse);
//
//
//        // ЦВЕТЫ *****
//
//        g.fillOval(140,490,10,10);
//        g.fillOval(140,480,10,10);
//        g.fillOval(135,485,10,10);
//        g.fillOval(145,485,10,10);
//
//        g.fillOval(135,400,15,10);
//        g.fillOval(140,400,15,10);
//        g.fillOval(140,395,10,15);
//        g.fillOval(140,400,10,15);
//
//        g.fillOval(140,415,10,10);
//        g.fillOval(145,415,15,10);
//        g.fillOval(145,405,10,15);
//        g.fillOval(145,415,10,15);
//        g.fillOval(145,415,10,15);
//
//        g.fillOval(150,350,10,10);
//        g.fillOval(145,345,10,10);
//        g.fillOval(147,355,10,10);
//        g.fillOval(143,355,10,10);
//        g.fillOval(140,349,10,10);
//
//        g.fillOval(140,540,10,10);
//        g.fillOval(140,530,10,10);
//        g.fillOval(135,535,10,10);
//        g.fillOval(145,535,10,10);
//
//
//        // РУКА *****
//
//        g.setColor(Color.BLACK);
//
//        GeneralPath hand = new GeneralPath();
//        hand.moveTo(165,320);
//
//        hand.lineTo(130,320);
//        hand.lineTo(133,350);
//        hand.lineTo(130,380);
//        hand.lineTo(133,420);
//        hand.lineTo(129,520);
//        hand.lineTo(127,540);
//
//        hand.lineTo(129,590); // бол
//        hand.lineTo(135,585);
//
//
//        hand.lineTo(140,610); //указ
//        hand.lineTo(145,612);
//        hand.lineTo(142,572); //под
//
//        hand.lineTo(149,620); //средний
//        hand.lineTo(155,619);
//
//        hand.lineTo(150,571); //под
//
//        hand.lineTo(159,608); //без
//        hand.lineTo(164,606);
//
//        hand.lineTo(159,568); //под
//
//        hand.lineTo(163,598); //миз
//        hand.lineTo(167,595);
//
//        hand.lineTo(164,555); //под
//
//        hand.lineTo(156,527);
//
//        hand.lineTo(165,450);
//
//
//        hand.closePath();
//        g.draw(hand);
//
//        g.drawLine(135,585,134,565); //боль
//
//        g.fillOval(129,581,3,12); //ногти
//        g.fillOval(141,605,4,12);
//        g.fillOval(150,615,5,12);
//        g.fillOval(160,602,4,12);
//        g.fillOval(164,590,3,12);
//
//        // ЦВЕТЫ ****
//
//        g.fillOval(143,487,7,7);
//        g.fillOval(143,403,7,7);
//        g.fillOval(146,415,9,9);
//        g.fillOval(145,350,9,9);
//        g.fillOval(140,535,10,10);
//
//        // ЗАКАТ ****
//
//        //земля 130 30
//
//        g.setColor(new Color(109, 119, 86));
//
//        g.fillRect(1790,210,130,30);
//        g.fillRect(1790,575,130,30);
//
//        g.setColor(new Color(131, 142, 85));
//
//        g.fillRect(1580,395,130,30);
//
//        g.setColor(new Color(31, 39, 2));
//
//        g.fillRect(1580,760,130,30);
//
//        //горизонт
//
//        g.setColor(Color.black);
//
//        g.drawLine(1790,210,1920,210);
//        g.drawLine(1580,395,1710,395);
//        g.drawLine(1790,575,1920,575);
//        g.drawLine(1580,760,1710,760);
//
//        //закат
//
//        g.setColor(new Color(188, 9, 9, 205));
//
//        Arc2D.Double arc2 = new Arc2D.Double(1810,195,30,30,0,180, Arc2D.CHORD);
//        g.fill(arc2);
//
//        Arc2D.Double arc3 = new Arc2D.Double(1870,560,30,30,0,180, Arc2D.CHORD);
//        g.fill(arc3);
//
//        g.fillOval(1630,325,30,30);
//
//        g.setColor(new Color(239, 231, 231));
//
//        g.fillOval(1630,690,30,30);
//
//        g.setColor(Color.black);
//
//        g.drawArc(1810,195,30,30,0,180);
//        g.drawArc(1870,560,30,30,0,180);
//
//        g.drawOval(1630,325,30,30);
//
//        g.drawOval(1630,690,30,30);
//
//
//
//
//        // ШЕЯ ****
//
//        GeneralPath neck = new GeneralPath();
//        neck.moveTo(180,120);
//        neck.lineTo(110,120);
//        neck.lineTo(110,155);
//        neck.lineTo(120,165);
//        neck.lineTo(120,200);
//        neck.lineTo(90,230);
//        neck.lineTo(200,230);
//        neck.lineTo(170,200);
//        neck.lineTo(170,165);
//        neck.lineTo(180,155);
//
//        neck.closePath();
//        g.draw(neck);
//
//        g.drawLine(120,165,135,180);
//        g.drawLine(135,180,155,180);
//        g.drawLine(155,180,170,165);
//
//        g.drawLine(135,155,155,155);
//
//        GeneralPath diamonds = new GeneralPath();
//        diamonds.moveTo(120,200);
//        diamonds.lineTo(127,192);
//        diamonds.lineTo(135,200);
//        diamonds.lineTo(145,185);
//        diamonds.lineTo(155,200);
//        diamonds.lineTo(163,192);
//        diamonds.lineTo(170,200);
//
//        diamonds.lineTo(163,208);
//        diamonds.lineTo(155,200);
//        diamonds.lineTo(145,215);
//        diamonds.lineTo(135,200);
//        diamonds.lineTo(127,208);
//        diamonds.lineTo(120,200);
//
//        diamonds.closePath();
//
//        g.setColor(new Color(188, 9, 9, 205));
//        g.fill(diamonds);
//
//        g.setColor(Color.black);
//        g.draw(diamonds);
//
//        // МАСКА *****
//
//        GeneralPath mask = new GeneralPath();
//        mask.moveTo(400,140);
//        mask.lineTo(380,120);
//        mask.lineTo(330,120);
//        mask.lineTo(310,140);
//        mask.lineTo(310,190);
//        mask.lineTo(330,220);
//        mask.lineTo(355,230);
//        mask.lineTo(380,220);
//        mask.lineTo(400,190);
//
//        mask.closePath();
//        g.draw(mask);
//
//        g.fillOval(320,160,30,15);
//        g.fillOval(360,160,30,15);
//
//        g.drawLine(340,200,370,200);
//
//
//        // STOP THINK ABOUT IT
//
//        g.setFont(new Font("Arial", Font.PLAIN, 36));
//        g.setColor(Color.black);
//        g.drawString("STOP", 1598, 185);
//        g.drawString("THINK", 1802, 375);
//        g.drawString("ABOUT", 1585, 555);
//        g.drawString("IT", 1840, 740);
//
//
//        g.setStroke(new BasicStroke(5f)); //веревки
//
//        g.drawOval(-750,-400,1500,500);
//        g.drawOval(400,-500, 1700,600);
//        g.drawOval(1400,-700, 1200,800);
//
//
//        g.setStroke(new BasicStroke(1f));
//
//    }
//
//    public static void drawClouds(Graphics2D g, Color c){
//        g.setColor(c);
//
//        g.fillOval(700,300,250,150);
//        g.fillOval(650,350,250,100);
//        g.fillOval(800,320,100,70);
//
//        g.fillOval(750,250,300,100);
//        g.fillOval(780,240,200,50);
//        g.fillOval(830,200,200,150);
//
//        g.fillOval(1000,700,300,100);
//        g.fillOval(1050,640,150,150);
//
//        g.fillOval(1150,450,300,100);
//        g.fillOval(1180,300,200,100);
//        g.fillOval(1130,200,200,150);
//
//        g.fillOval(550,550,400,200);
//    }
//
//    public static void drawButton(Graphics2D g, Color c1, Color c2) {
//
//        g.setColor(c1);
//
//        GeneralPath path1 = new GeneralPath();
//        path1.moveTo(705,945);
//        path1.lineTo(700,955);
//        path1.lineTo(700,980);
//        path1.lineTo(724,990);
//        path1.lineTo(729,967);
//        path1.lineTo(729,945);
//        path1.closePath();
//
//        g.fill(path1);
//
//        g.setColor(c2);
//
//        GeneralPath path2 = new GeneralPath();//ENXYOH
//        path2.moveTo(705, 945);
//        path2.lineTo(700, 955);
//        path2.lineTo(700, 980);
//        path2.lineTo(724, 990);
//        path2.lineTo(724, 955);
//        path2.lineTo(729, 945);
//        path2.closePath();
//
//        g.draw(path2);
//
//        g.drawLine(700, 955, 724, 955);//ON
//        g.drawLine(729,945,729,967);//HK
//        g.drawLine(724,990,729,967);//YK
//        //g.drawLine(724, 990, 730, 965);//YZ
//    }
//
//    public static void drawPhoto(Graphics2D g){
//        GeneralPath photo = new GeneralPath();
//        photo.moveTo(770,930);
//        photo.lineTo(1220,930);
//        photo.lineTo(1280,1210);
//        photo.lineTo(730,1210);
//        photo.closePath();
//
//        g.setColor(Color.white);
//        g.fill(photo);
//
//        g.setColor(new Color(55, 7, 7));
//
//        GeneralPath photoWhite = new GeneralPath();
//        photoWhite.moveTo(780,940);
//        photoWhite.lineTo(1210,940);
//        photoWhite.lineTo(1270,1200);
//        photoWhite.lineTo(740,1200);
//
//        photoWhite.closePath();
//
//        g.fill(photoWhite);
//
//        GeneralPath photoFrame = new GeneralPath();
//        photoFrame.moveTo(730,1210);
//        photoFrame.lineTo(740,1170);
//        photoFrame.lineTo(1270,1170);
//        photoFrame.lineTo(1280,1210);
//
//        photoFrame.closePath();
//
//        g.setColor(Color.white);
//
//        g.fill(photoFrame);
//    }
//
//    public static void lowerPartPolaroid(Graphics2D g){
//
//
//        g.setColor(Color.darkGray);
//        GeneralPath trapezoid1 = new GeneralPath(); //нижняя
//        trapezoid1.moveTo(740,930);
//        trapezoid1.lineTo(1260,930);
//        trapezoid1.lineTo(1280,1000);
//        trapezoid1.lineTo(720,1000);
//        trapezoid1.closePath();
//
//
//        g.fill(trapezoid1);
//
//
//        g.setColor(Color.darkGray);
//        g.fillRect(720,1000,560,70); //нижний
//
//        g.setColor(Color.black);
//        g.drawLine(720,1000,1280,1000); //2 линии внизу
//
//        g.drawRect(750-1,1040,500+1,10);
//
//        g.fillRect(750,1050,500,20); //выезд
//
//        g.drawLine(720,1000,730,965);
//        g.drawLine(1280,1000,1260,930);
//
//    }
//
//    public static void Polaroid(Graphics2D g){
//        g.setColor(Color.darkGray);
//
//        g.fillRect(750, 710, 500,220); //основной
//
//        GeneralPath trapezoid0 = new GeneralPath(); //верхняя
//        trapezoid0.moveTo(750,710);
//        trapezoid0.lineTo(760,700);
//        trapezoid0.lineTo(1240,700);
//        trapezoid0.lineTo(1250,710);
//        trapezoid0.closePath();
//
//        g.fill(trapezoid0);
//
//        g.setColor(Color.darkGray);
//
//
//
//        GeneralPath sideRight = new GeneralPath(); // правая боковина
//        sideRight.moveTo(1250,930);
//        sideRight.lineTo(1260,930);
//        sideRight.lineTo(1260,870);
//        sideRight.lineTo(1250,860);
//        sideRight.closePath();
//
//        g.fill(sideRight);
//
//        GeneralPath left = new GeneralPath(); //вся левая частичка
//        left.moveTo(750,930);
//        left.lineTo(750,860);
//        left.lineTo(740,870);
//        left.lineTo(740,900);
//        left.lineTo(710,920);
//        left.lineTo(710,920);
//        left.lineTo(710,930);
//        left.lineTo(715,930);
//        left.lineTo(705,940);
//        left.lineTo(705,945);
//        left.lineTo(729,945);
//        left.lineTo(729,955);
//        left.lineTo(724,965);
//        left.lineTo(745,965);
//        left.lineTo(755,930);
//
//        left.closePath();
//
//        g.fill(left);
//
//
//        g.setColor(Color.black);
//
//        g.drawLine(750,930,1260,930);
//
//
//        GeneralPath path0 = new GeneralPath();//сапог
//        path0.moveTo(750,930);
//        path0.lineTo(750,870);
//        path0.lineTo(740,870);
//        path0.lineTo(740,920);
//        path0.lineTo(710,920);
//        path0.lineTo(710,930);
//        path0.closePath();
//
//        g.draw(path0);
//
//        GeneralPath path1 = new GeneralPath();//ACEFGB
//        path1.moveTo(715,930);
//        path1.lineTo(705,940);
//        path1.lineTo(705,945);
//        path1.lineTo(737,945);
//        path1.lineTo(740,935);
//        path1.lineTo(740,930);
//        path1.closePath();
//
//        g.draw(path1);
//
//        g.drawLine(705,940,737,940);//CD
//        g.drawLine(737,940,737,945);//DF
//        g.drawLine(740,930,737,940);//BD
//
//
//
//        GeneralPath path3 = new GeneralPath(); //BIWPMHFG
//        path3.moveTo(740,930);
//        path3.lineTo(755,930);
//        path3.lineTo(745,965);
//        path3.lineTo(724,965);
//        path3.lineTo(729,955);
//        path3.lineTo(729,945);
//        path3.lineTo(737,945);
//        path3.lineTo(740,935);
//        path3.closePath();
//
//        g.draw(path3);
//
//
//        g.drawRect(1250,870,10,60);
//        g.drawLine(1250,870,1250,860); // правый контур у боковины
//
//
//        GeneralPath trapezoid2 = new GeneralPath(); //черная сверху открывашка
//        trapezoid2.moveTo(960,720);
//        trapezoid2.lineTo(955,620);
//        trapezoid2.lineTo(1045,620);
//        trapezoid2.lineTo(1040,720);
//        trapezoid2.closePath();
//
//        g.fill(trapezoid2);
//
//        GeneralPath trapezoidLeft = new GeneralPath(); //левая черная открывашка
//        trapezoidLeft.moveTo(750,710);
//        trapezoidLeft.lineTo(730,610);
//        trapezoidLeft.lineTo(760,610);
//        trapezoidLeft.lineTo(760,700);
//        trapezoidLeft.closePath();
//
//        g.fill(trapezoidLeft);
//
//        GeneralPath trapezoidRight = new GeneralPath(); //правая черная открывашка
//        trapezoidRight.moveTo(1250,710);
//        trapezoidRight.lineTo(1270,610);
//        trapezoidRight.lineTo(1240,610);
//        trapezoidRight.lineTo(1240,700);
//        trapezoidRight.closePath();
//
//        g.fill(trapezoidRight);
//
//        g.setColor(Color.darkGray);
//
//        GeneralPath leftGrey = new GeneralPath(); //серая левая открывашка
//        leftGrey.moveTo(750,710);
//        leftGrey.lineTo(730,610);
//        leftGrey.lineTo(720,610);
//        leftGrey.lineTo(740,720);
//        leftGrey.lineTo(750,720);
//        leftGrey.closePath();
//
//        g.fill(leftGrey);
//
//        GeneralPath rightGrey = new GeneralPath(); //серая правая открывашка
//        rightGrey.moveTo(1250,710);
//        rightGrey.lineTo(1270,610);
//        rightGrey.lineTo(1280,610);
//        rightGrey.lineTo(1260,720);
//        rightGrey.lineTo(1250,720);
//        rightGrey.closePath();
//
//        g.fill(rightGrey);
//
//
//        // g.drawLine(750,710,730,610);
//        // g.drawLine(1250,710,1270,610);
//
//        g.setColor(Color.darkGray);
//
//        g.fillRect(710,460, 580,180);//открывашка
//
//        g.setColor(Color.black);
//
//        g.fillOval(930, 745, 140,140); //камера
//
//        g.fillRect(1140,720,100,100); //просмотр
//
//        g.fillRect(1140,850,50,50); //зернистость
//
//        g.drawRect(960,900,80,20); //под камерой стрелочки
//        g.fillRect(995,898,10,25);
//
//        g.drawRect(760,900,150,10); //бегунок под надписью
//        g.fillRect(780,895,10,20);
//
//        g.fillRect(740,480,520,130); //на открывашке
//
//        g.setFont(new Font("Arial", Font.PLAIN, 40));
//        g.setColor(Color.lightGray);
//        g.drawString("Polaroid", 765, 540);
//
//        g.setFont(new Font("Arial", Font.PLAIN, 30));
//        g.setColor(new Color(99, 155, 228));
//        g.drawString("close up", 775, 800);
//
//        g.setFont(new Font("Arial", Font.PLAIN, 25));
//        g.setColor(Color.white);
//        g.drawString("6 3 6", 815, 770);
//
//        g.setColor(Color.white);
//        g.drawLine(800,775,880,775);
//
//
//
//        g.setColor(new Color(250, 201, 109));
//        g.fillRect(1060,480,200,130); //вспышка
//
//    }

