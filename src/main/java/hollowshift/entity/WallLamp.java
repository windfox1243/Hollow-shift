package hollowshift.entity;

import java.awt.Color;
import java.awt.Graphics2D;

<<<<<<< HEAD
/** An old work light. Some are steady, some flicker, some are dead; switches to red alarm on breaker surge. */
=======
/** An old work light. Some are steady, some flicker, some are dead. */
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
public final class WallLamp extends Fixture implements LightSource {
    public enum Mode { STEADY, FLICKER, DEAD }

    private final Mode mode;
    private double t;
    private double level = 1;
    private double nextFlicker;
<<<<<<< HEAD
    private int alarmLevel;
    private double alarmOffset;
    private double alarmTime;
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0

    public WallLamp(double x, double y, Mode mode) {
        super(x, y);
        this.mode = mode;
    }

<<<<<<< HEAD
    public void setAlarm(int alarmLevel, double phaseOffset) {
        if (alarmLevel > this.alarmLevel) {
            this.alarmLevel = alarmLevel;
            this.alarmOffset = phaseOffset;
            this.alarmTime = 0;
            this.level = phaseOffset == 0 ? 1.0 : Math.max(0, Math.cos(phaseOffset));
        }
    }

    public boolean isAlarm() {
        return alarmLevel > 0;
    }

=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    @Override
    protected String sprite() {
        return "lamp";
    }

    @Override
    public void update(double dt) {
        t += dt;
<<<<<<< HEAD
        if (alarmLevel > 0) {
            alarmTime += dt;
            double freq = alarmLevel >= 2 ? 6.5 : 3.8;
            double s = Math.cos(alarmTime * freq + alarmOffset);
            level = s > 0.15 ? Math.pow((s - 0.15) / 0.85, 0.75) : 0.0;
            return;
        }
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
        if (mode == Mode.FLICKER) {
            nextFlicker -= dt;
            if (nextFlicker <= 0) {
                level = world.rng.chance(0.3) ? 0.05 : world.rng.range(0.6, 1.0);
                nextFlicker = level < 0.1 ? world.rng.range(0.05, 0.25) : world.rng.range(0.1, 1.6);
            }
        }
    }

    @Override
    public void render(Graphics2D g, int ox, int oy) {
        super.render(g, ox, oy);
<<<<<<< HEAD
        int bx = (int) x - 2 - ox, by = (int) y - 6 - oy;
        if (alarmLevel > 0) {
            if (level > 0.05) {
                int alpha = (int) (150 * level);
                g.setColor(new Color(235, 30, 24, alpha));
                g.fillOval(bx, by, 6, 6);
            } else {
                g.setColor(new Color(0, 0, 0, 140));
                g.fillOval(bx, by, 6, 6);
            }
        } else if (mode == Mode.DEAD || level < 0.1) {
            g.setColor(new Color(0, 0, 0, 140));
            g.fillOval(bx, by, 6, 6);
=======
        if (mode == Mode.DEAD || level < 0.1) {
            g.setColor(new Color(0, 0, 0, 140));
            g.fillOval((int) x - 2 - ox, (int) y - 6 - oy, 6, 6);
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
        }
    }

    @Override
    public double lightX() {
        return x;
    }

    @Override
    public double lightY() {
        return y - 2;
    }

    @Override
    public double lightRadius() {
<<<<<<< HEAD
        if (alarmLevel > 0) {
            if (level <= 0.01) return 0;
            double base = mode == Mode.DEAD ? 24 : (alarmLevel >= 2 ? 46 : 40);
            return base * (0.4 + 0.6 * level);
        }
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
        return mode == Mode.DEAD ? 0 : 62 * (0.85 + 0.15 * level);
    }

    @Override
    public double lightIntensity() {
<<<<<<< HEAD
        if (alarmLevel > 0) {
            double max = mode == Mode.DEAD ? (alarmLevel >= 2 ? 0.24 : 0.16) : (alarmLevel >= 2 ? 0.36 : 0.28);
            return max * level;
        }
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
        return mode == Mode.DEAD ? 0 : 0.55 * level;
    }

    @Override
    public Color lightTint() {
<<<<<<< HEAD
        if (alarmLevel > 0) return new Color(230, 22, 18, alarmLevel >= 2 ? 60 : 45);
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
        return new Color(255, 220, 150, 35);
    }
}
