package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class DrawPanel extends JPanel {
    private Room room;
    private Timer timer;

    private final Dimension LOGICAL_SIZE = new Dimension(2000, 1300);
    private double manualZoom = 1.0;

    public DrawPanel() {
        setBackground(new Color(248, 221, 221));

        room = new Room(LOGICAL_SIZE.width, LOGICAL_SIZE.height);

        timer = new Timer(30, e -> {
            room.update(0.03);
            repaint();
        });
        timer.start();
    }

    public void setManualZoom(double zoom) {
        this.manualZoom = zoom;
        repaint();
    }

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);
        Graphics2D g = (Graphics2D) gr;

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        Dimension currentSize = getSize();


        double scaleX = (double) currentSize.width / LOGICAL_SIZE.width;
        double scaleY = (double) currentSize.height / LOGICAL_SIZE.height;

        AffineTransform oldTransform = g.getTransform();

        g.translate(currentSize.width / 2.0, currentSize.height / 2.0);

        g.scale(scaleX * manualZoom, scaleY * manualZoom);

        g.translate(-LOGICAL_SIZE.width / 2.0, -LOGICAL_SIZE.height / 2.0);

        room.drawRoom(g);
        g.setTransform(oldTransform);
    }
}
