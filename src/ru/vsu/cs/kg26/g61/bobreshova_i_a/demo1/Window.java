package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Window implements Updatable {

    private final double x0, y0, w0, h0;
    private final Color color_depth, color_frame, color_sky;

    private final double skyX, skyY, skyW, skyH, skyRight;
    private final double dif = 30;

    private final List<Clouds> activeClouds = new ArrayList<>();
    private final List<Clouds> respawnedClouds = new ArrayList<>();
    private final List<Mountains> mountains = new ArrayList<>();

    private final WindowCrossbars windowCrossbars;
    private static final Random rnd = new Random();

    public Window(double x0, double y0, double w0, double h0,
                  Color color_depth, Color color_frame, Color color_sky) {

        this.x0 = x0;
        this.y0 = y0;
        this.w0 = w0;
        this.h0 = h0;
        this.color_depth = color_depth;
        this.color_frame = color_frame;
        this.color_sky = color_sky;

        this.skyX = x0 + 2 * dif;
        this.skyY = y0 + 2 * dif;
        this.skyW = w0 - 4 * dif;
        this.skyH = h0 - 4 * dif;
        this.skyRight = skyX + skyW;

        generateClouds(4, skyX, skyY, skyRight, skyY + skyH);
        generateMountain(6, (int)(skyX + 40), (int)(skyRight - 40), (int)(skyY + skyH), 100, 200, new Color(160, 170, 180));
        generateMountain(5, (int)(skyX + 40), (int)(skyRight - 40), (int)(skyY + skyH), 150, 300, new Color(90, 100, 110));

        this.windowCrossbars = new WindowCrossbars(990, 100, 30, 720, 310, new Color(124, 81, 68));
    }

    public void drawWindow(Graphics2D g) {

        g.setColor(color_depth);
        g.fillRect((int) x0, (int) y0, (int) w0, (int) h0);

        g.setColor(color_frame);
        g.fillRect((int) (x0 + dif), (int) (y0 + dif), (int) (w0 - 2 * dif), (int) (h0 - 2 * dif));

        g.setColor(color_sky);
        g.fillRect((int) skyX, (int) skyY, (int) skyW, (int) skyH);


        Shape oldClip = g.getClip();
        g.setClip(new Rectangle2D.Double(skyX, skyY, skyW, skyH));


        for (Mountains m : mountains) {
            m.drawMountains(g);
        }
        for (Clouds c : activeClouds) {
            c.drawClouds(g);
        }
        for (Clouds c : respawnedClouds) {
            c.drawClouds(g);
        }

        g.setClip(oldClip);

        windowCrossbars.drawWindowCrossbars(g);
    }

    private void generateClouds(int n, double left, double top, double right, double bottom) {
        double dx = (right - left) / (double) (n + 1);
        double w = dx / 2;
        double h = w / 3;

        for (int i = 0; i < n; i++) {
            double x = left + dx * (i + 1) + (rnd.nextDouble() * 2 - 1) * w / 2;
            double y = top + rnd.nextDouble() * (bottom - top);
            double vx = 15 + rnd.nextDouble() * 25;

            activeClouds.add(new Clouds(x, y, vx, (int) w, (int) h, Color.white));
        }
    }

    private void generateMountain(int n, int left, int right, int baseY, int minHeight, int maxHeight, Color c) {
        double dx = (right - left) / (double) (n);

        for (int i = 0; i < n; i++) {
            double w = dx * (1.1 + rnd.nextDouble() * 0.4);
            double h = minHeight + rnd.nextDouble() * (maxHeight - minHeight);
            double x = left + (dx * i) - (dx * 0.2) + (rnd.nextDouble() * dx * 0.4);

            mountains.add(new Mountains(x, baseY, w, h, c));
        }
    }

    @Override
    public void update(double dt) {

        Iterator<Clouds> it = activeClouds.iterator();
        while (it.hasNext()) {
            Clouds c = it.next();
            c.update(dt);

            if (c.isFullyOutRight(skyRight)) {
                c.respawn(skyX, skyY, skyY + skyH);
                respawnedClouds.add(c);
                it.remove();
            }
        }


        Iterator<Clouds> it2 = respawnedClouds.iterator();
        while (it2.hasNext()) {
            Clouds c = it2.next();
            c.update(dt);

            if (c.hasEnteredSky(skyX)) {
                activeClouds.add(c);
                it2.remove();
            }
        }
    }
}