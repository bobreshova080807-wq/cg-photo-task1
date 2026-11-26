package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private Room room;
    private Timer timer;

    public DrawPanel() {
        // Создаём комнату с логическим размером сцены
        room = new Room(2000, 1300);

        // Таймер для анимации (облака, полароид и т.д.)
        timer = new Timer(30, e -> {
            room.update(0.03); // dt = 30 мс ≈ 0.03 сек
            repaint();         // Перерисовываем панель
        });
        timer.start();
    }

    @Override
    public void paint(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        super.paint(g);

        // Базовое сглаживание
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Просто рисуем сцену в её реальных координатах (2000x1300)
        // Никакого g.scale() или g.translate() здесь нет
        room.drawRoom(g);
    }
}