package ru.vsu.cs.kg26.g61.bobreshova_i_a.demo1;

import java.awt.*;

public class Polaroid implements Updatable {

    private double x0, y0, w, h;
    private Color c_base, c_line, c_polaroid, c_blue, c_white, c_yellow;

    private Photo photo;
    private ButtonPolaroid button;
    private Flash flash;

    private enum State {
        IDLE, PRESSING, RELEASING, FLASH, PAUSE_AFTER_FLASH,
        SLIDING_OUT, COLOR_CHANGING, SLIDING_AWAY
    }

    private State state = State.IDLE;
    private double stateTimer = 0;

    private double currentOffset = -20;
    private double buttonOffset = 0;
    private float colorProgress = 0.0f;
    private double flashProgress = 0.0;

    private final double RESET_DELAY = 2.0;
    private final double PRESS_DURATION = 0.5;
    private final double RELEASE_DURATION = 0.3;
    private final double MAX_BUTTON_PRESS = 15.0;

    private final double FLASH_DURATION = 0.15;
    private final double PAUSE_AFTER_FLASH_DURATION = 0.3;

    private final double SLIDE_SPEED = 100;
    private final double VISIBLE_OFFSET = 250;
    private final double COLOR_CHANGE_DURATION = 1.5;
    private final double OFFSCREEN_OFFSET = 1500;

    private Color initialPhotoColor;
    private Color targetPhotoColor;

    public Polaroid(double x0, double y0, double w, double h,
                    Color c_base, Color c_line, Color c_polaroid,
                    Color c_blue, Color c_white, Color c_yellow,
                    Color initialPhotoColor, Color targetPhotoColor) {

        this.x0 = x0;
        this.y0 = y0;
        this.w = w;
        this.h = h;
        this.c_base = c_base;
        this.c_line = c_line;
        this.c_polaroid = c_polaroid;
        this.c_blue = c_blue;
        this.c_white = c_white;
        this.c_yellow = c_yellow;

        this.initialPhotoColor = initialPhotoColor;
        this.targetPhotoColor = targetPhotoColor;

        this.photo = new Photo(x0, y0, w * 0.65, h * 0.85, Color.WHITE);
        this.button = new ButtonPolaroid(x0, y0, w, h, c_base, c_line);

        double flashX = x0 + 3 * w / 28;
        double flashY = y0 - 55 * h / 37;
        double flashW = 5 * w / 14;
        double flashH = 12 * h / 37;
        double flashCx = flashX + flashW / 2;
        double flashCy = flashY + flashH / 2;
        double flashMaxRadius = Math.max(flashW, flashH) * 4;

        this.flash = new Flash(flashCx, flashCy, flashMaxRadius);
    }

    @Override
    public void update(double dt) {
        stateTimer += dt;

        switch (state) {
            case IDLE:
                if (stateTimer >= RESET_DELAY) {
                    state = State.PRESSING;
                    stateTimer = 0;
                    buttonOffset = 0;
                }
                break;

            case PRESSING:
                buttonOffset = (stateTimer / PRESS_DURATION) * MAX_BUTTON_PRESS;
                if (stateTimer >= PRESS_DURATION) {
                    buttonOffset = MAX_BUTTON_PRESS;
                    state = State.RELEASING;
                    stateTimer = 0;
                }
                break;

            case RELEASING:
                buttonOffset = MAX_BUTTON_PRESS - (stateTimer / RELEASE_DURATION) * MAX_BUTTON_PRESS;
                if (stateTimer >= RELEASE_DURATION) {
                    buttonOffset = 0;
                    state = State.FLASH;
                    stateTimer = 0;
                    flashProgress = 0.0;
                }
                break;

            case FLASH:
                if (stateTimer < FLASH_DURATION / 2) {
                    flashProgress = stateTimer / (FLASH_DURATION / 2);
                } else if (stateTimer < FLASH_DURATION) {
                    flashProgress = 1.0 - (stateTimer - FLASH_DURATION / 2) / (FLASH_DURATION / 2);
                } else {
                    flashProgress = 0.0;
                    state = State.PAUSE_AFTER_FLASH;
                    stateTimer = 0;
                }
                break;

            case PAUSE_AFTER_FLASH:
                if (stateTimer >= PAUSE_AFTER_FLASH_DURATION) {
                    state = State.SLIDING_OUT;
                    stateTimer = 0;
                    currentOffset = -20;
                }
                break;

            case SLIDING_OUT:
                currentOffset += SLIDE_SPEED * dt;
                if (currentOffset >= VISIBLE_OFFSET) {
                    currentOffset = VISIBLE_OFFSET;
                    state = State.COLOR_CHANGING;
                    stateTimer = 0;
                }
                break;

            case COLOR_CHANGING:
                colorProgress += (float) (dt / COLOR_CHANGE_DURATION);
                if (colorProgress >= 1.0f) {
                    colorProgress = 1.0f;
                    state = State.SLIDING_AWAY;
                    stateTimer = 0;
                }
                break;

            case SLIDING_AWAY:
                currentOffset += SLIDE_SPEED * 1.5 * dt;
                if (currentOffset >= OFFSCREEN_OFFSET) {
                    state = State.IDLE;
                    stateTimer = 0;
                    currentOffset = -20;
                    colorProgress = 0.0f;
                }
                break;
        }
    }

    private Color interpolateColor(Color c1, Color c2, float ratio) {
        float r = c1.getRed() + (c2.getRed() - c1.getRed()) * ratio;
        float g = c1.getGreen() + (c2.getGreen() - c1.getGreen()) * ratio;
        float b = c1.getBlue() + (c2.getBlue() - c1.getBlue()) * ratio;
        float a = c1.getAlpha() + (c2.getAlpha() - c1.getAlpha()) * ratio;
        return new Color((int) r, (int) g, (int) b, (int) a);
    }

    public void drawPolaroid(Graphics2D g) {
        Color currentPhotoColor = interpolateColor(initialPhotoColor, targetPhotoColor, colorProgress);

        photo.drawPhoto(g, (int) currentOffset, currentPhotoColor);


        g.setColor(c_base);
        g.setStroke(new BasicStroke(1f));

        int[] x_base = {(int) (x0 - w / 2), (int) (x0 - w / 2), (int) (x0 - 13 * w / 28), (int) (x0 - 13 * w / 28), (int) (x0 - 25 * w / 56), (int) (x0 - 25 * w / 56), (int) (x0 - 3 * w / 7), (int) (x0 + 3 * w / 7),
                (int) (x0 + 25 * w / 56), (int) (x0 + 25 * w / 56), (int) (x0 + 13 * w / 28), (int) (x0 + 13 * w / 28), (int) (x0 + w / 2), (int) (x0 + w / 2)};
        int[] y_base = {(int) (y0), (int) (y0 - 7 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 20 * h / 37), (int) (y0 - 21 * h / 37), (int) (y0 - 36 * h / 37), (int) (y0 - h),
                (int) (y0 - h), (int) (y0 - 36 * h / 37), (int) (y0 - 21 * h / 37), (int) (y0 - 20 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 7 * h / 37), (int) (y0)};
        g.fillPolygon(x_base, y_base, x_base.length);


        g.setColor(c_line);
        g.drawPolygon(x_base, y_base, x_base.length);

        g.drawLine((int) (x0 - 25 * w / 56), (int) (y0 - 14 * h / 37), (int) (x0 + 13 * w / 28), (int) (y0 - 14 * h / 37));
        g.drawLine((int) (x0 - w / 2), (int) (y0 - 7 * h / 37), (int) (x0 + w / 2), (int) (y0 - 7 * h / 37));
        g.drawLine((int) (x0 - 25 * w / 56), (int) (y0 - 36 * h / 37), (int) (x0 + 25 * w / 56), (int) (y0 - 36 * h / 37));

        g.setColor(c_base);
        int[] x_far = {(int) (x0 - 13 * w / 28), (int) (x0 - 13 * w / 28), (int) (x0 - 29 * w / 56), (int) (x0 - 29 * w / 56)};
        int[] y_far = {(int) (y0 - 14 * h / 37), (int) (y0 - 17 * h / 37), (int) (y0 - 15 * h / 37), (int) (y0 - 14 * h / 37)};
        g.fillPolygon(x_far, y_far, x_far.length);

        button.drawButtonPolaroid(g, buttonOffset);


        g.setColor(c_base);
        int[] x_par = {(int)(x0 - 13 * w / 28), (int)(x0 - 57 * w / 112), (int)(x0 - 59 * w / 112), (int)(x0 - 263 * w / 560), (int)(x0 - 13 * w / 28), (int)(x0 - 13 * w / 28),
                (int)(x0 - 263 * w / 560), (int)(x0 - 59 * w / 112), (int)(x0 - 59 * w / 112), (int)(x0 - 263 * w / 560), (int)(x0 - 263 * w / 560)};
        int[] y_par = {(int)(y0 - 14 * h / 37), (int)(y0 - 14 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 69 * h / 185), (int)(y0 - 27 * h / 74),
                (int)(y0 - 25 * h / 74), (int)(y0 - 25 * h / 74), (int)(y0 - 13 * h / 37), (int)(y0 - 13 * h / 37), (int)(y0 - 25 * h / 74)};
        g.fillPolygon(x_par, y_par, x_par.length);

        int[] x_fix = {(int) (x0 - 13 * w / 28), (int) (x0 - 13 * w / 28), (int) (x0 - 263 * w / 560), (int) (x0 - 271 * w / 560), (int) (x0 - 271 * w / 560),
                (int) (x0 - 69 * w / 140), (int) (x0 - 51 * w / 112), (int) (x0 - 7 * w / 16), (int) (x0 - 13 * w / 28)};
        int[] y_fix = {(int) (y0 - 14 * h / 37), (int) (y0 - 27 * h / 74), (int) (y0 - 25 * h / 74), (int) (y0 - 25 * h / 74), (int) (y0 - 23 * h / 74),
                (int) (y0 - 21 * h / 74), (int) (y0 - 21 * h / 74), (int) (y0 - 14 * h / 37), (int) (y0 - 14 * h / 37)};
        g.fillPolygon(x_fix, y_fix, x_fix.length);


        g.setColor(c_line);
        int[] x_angle = {(int) (x0 - 13 * w / 28), (int) (x0 - 25 * w / 56), (int) (x0 - 25 * w / 56), (int) (x0 - 13 * w / 28), (int) (x0 - 13 * w / 28), (int) (x0 - 29 * w / 56),
                (int) (x0 - 13 * w / 28), (int) (x0 - 29 * w / 56), (int) (x0 - 29 * w / 56), (int) (x0 - 25 * w / 56), (int) (x0 - 25 * w / 56)};
        int[] y_angle = {(int) (y0 - 20 * h / 37), (int) (y0 - 20 * h / 37), (int) (y0 - 21 * h / 37), (int) (y0 - 20 * h / 37), (int) (y0 - 15 * h / 37), (int) (y0 - 15 * h / 37),
                (int) (y0 - 17 * h / 37), (int) (y0 - 15 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 20 * h / 37)};
        g.drawPolygon(x_angle, y_angle, x_angle.length);

        int[] x_r = {(int) (x0 + 13 * w / 28), (int) (x0 + 25 * w / 56), (int) (x0 + 25 * w / 56), (int) (x0 + 13 * w / 28), (int) (x0 + 13 * w / 28), (int) (x0 + 25 * w / 56)};
        int[] y_r = {(int) (y0 - 20 * h / 37), (int) (y0 - 21 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 14 * h / 37), (int) (y0 - 20 * h / 37), (int) (y0 - 20 * h / 37)};
        g.drawPolygon(x_r, y_r, x_r.length);

        g.drawPolygon(x_par, y_par, x_par.length);
        g.drawPolygon(x_fix, y_fix, x_fix.length);


        g.drawRect((int) (x0 - 25 * w / 56), (int) (y0 - 3 * h / 37), (int) (25 * w / 28), (int) (h / 37));
        g.fillRect((int) (x0 - 25 * w / 56), (int) (y0 - 2 * h / 37), (int) (25 * w / 28), (int) (2 * h / 37));


        int[] x_op = {(int)(x0 - 9 * h / 112), (int)(x0 - w / 14), (int)(x0 + w / 14), (int)(x0 + 9 * h / 112)};
        int[] y_op = {(int)(y0 - 35 * h / 37), (int)(y0 - 45 * h / 37), (int)(y0 - 45 * h / 37), (int)(y0 - 35 * h / 37)};
        g.fillPolygon(x_op, y_op, x_op.length);


        int[] x_op_line_left = {(int) (x0 - 25 * w / 56), (int) (x0 - 27 * w / 56), (int) (x0 - 3 * w / 7), (int) (x0 - 3 * w / 7)};
        int[] y_op_line_left = {(int) (y0 - 36 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - h)};
        g.fillPolygon(x_op_line_left, y_op_line_left, x_op_line_left.length);

        int[] x_op_line_right = {(int) (x0 + 25 * w / 56), (int) (x0 + 27 * w / 56), (int) (x0 + 3 * w / 7), (int) (x0 + 3 * w / 7)};
        int[] y_op_line_right = {(int) (y0 - 36 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - h)};
        g.fillPolygon(x_op_line_right, y_op_line_right, x_op_line_right.length);

        g.setColor(c_base);

        int[] x_op_base_left = {(int) (x0 - 25 * w / 56), (int) (x0 - 27 * w / 56), (int) (x0 - w / 2), (int) (x0 - 13 * w / 28), (int) (x0 - 25 * w / 56)};
        int[] y_op_base_left = {(int) (y0 - 36 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 35 * h / 37), (int) (y0 - 35 * h / 37)};
        g.fillPolygon(x_op_base_left, y_op_base_left, x_op_base_left.length);

        int[] x_op_base_right = {(int) (x0 + 25 * w / 56), (int) (x0 + 27 * w / 56), (int) (x0 + w / 2), (int) (x0 + 13 * w / 28), (int) (x0 + 25 * w / 56)};
        int[] y_op_base_right = {(int) (y0 - 36 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 46 * h / 37), (int) (y0 - 35 * h / 37), (int) (y0 - 35 * h / 37)};
        g.fillPolygon(x_op_base_right, y_op_base_right, x_op_base_right.length);

        g.setColor(c_line);
        g.drawPolygon(x_op_base_left, y_op_base_left, x_op_base_left.length);
        g.drawPolygon(x_op_base_right, y_op_base_right, x_op_base_right.length);


        g.setColor(c_base);
        g.fillRect((int) (x0 - 29 * w / 56), (int) (y0 - 61 * h / 37), (int) (29 * w / 28), (int) (18 * h / 37));

        g.setColor(c_line);
        g.drawRect((int) (x0 - 29 * w / 56), (int) (y0 - 61 * h / 37), (int) (29 * w / 28), (int) (18 * h / 37));


        g.fillOval((int) (x0 - w / 8), (int) (y0 - 65 * h / 74), (int) (w / 4), (int) (14 * h / 37));
        g.fillRect((int) (x0 + w / 4), (int) (y0 - 35 * h / 37), (int) (5 * w / 28), (int) (10 * h / 37));
        g.fillRect((int) (x0 + w / 4), (int) (y0 - 22 * h / 37), (int) (5 * w / 56), (int) (5 * h / 37));

        g.drawRect((int) (x0 - w / 14), (int) (y0 - 17 * h / 37), (int) (w / 7), (int) (2 * h / 37));
        g.fillRect((int) (x0 - w / 112), (int) (y0 - 35 * h / 74), (int) (w / 56), (int) (5 * h / 74));

        g.drawRect((int) (x0 - 3 * w / 7), (int) (y0 - 17 * h / 37), (int) (15 * w / 56), (int) (h / 37));
        g.fillRect((int) (x0 - 11 * w / 28), (int) (y0 - 35 * h / 74), (int) (w / 56), (int) (2 * h / 37));

        g.fillRect((int) (x0 - 13 * w / 28), (int) (y0 - 59 * h / 37), (int) (13 * w / 14), (int) (13 * h / 37));


        g.setColor(c_polaroid);
        g.setFont(new Font("Arial", Font.PLAIN, 40));
        g.drawString("Polaroid", (int) (x0 - 47 * w / 112), (int) (y0 - 53 * h / 37));

        g.setColor(c_blue);
        g.setFont(new Font("Arial", Font.PLAIN, 30));
        g.drawString("close up", (int) (x0 - 45 * w / 112), (int) (y0 - 27 * h / 37));

        g.setColor(c_white);
        g.setFont(new Font("Arial", Font.PLAIN, 25));
        g.drawString("6 3 6", (int) (x0 - 37 * w / 112), (int) (y0 - 30 * h / 37));

        g.drawLine((int) (x0 - 5 * w / 14), (int) (y0 - 59 * h / 74), (int) (x0 - 3 * w / 14), (int) (y0 - 59 * h / 74));

        g.setColor(c_yellow);
        g.fillRect((int)(x0 + 3 * w / 28), (int)(y0 - 59 * h / 37), (int)(5 * w / 14), (int)(13 * h / 37));

        flash.draw(g, flashProgress);
    }
}
