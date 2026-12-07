package hollowshift.game;

import hollowshift.engine.Rng;
import hollowshift.engine.Window;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Stroke;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Lightweight world-space VFX: rust/dust/spark particles, shockwave rings and brief impact flashes. */
public final class Effects {
    private static final class Particle {
        double x, y, vx, vy, gravity;
        double life, maxLife;
        int size;
        int r, g, b;
        boolean glowing;
    }

    private static final class Shockwave {
        double x, y, maxRadius;
        double life, maxLife;
        int r, g, b;
    }

    private final List<Particle> particles = new ArrayList<>();
    private final List<Shockwave> shockwaves = new ArrayList<>();
    private double flashTimer;
    private double whiteDuration;
    private double redDuration;

    public void emitRust(double x, double y, double dirX, int count, Rng rng) {
        for (int i = 0; i < count; i++) {
            Particle p = new Particle();
            p.x = x + rng.range(-3, 3);
            p.y = y + rng.range(-6, 1);
            p.vx = dirX * rng.range(6, 22) + rng.range(-12, 12);
            p.vy = rng.range(-18, 6);
            p.gravity = 95;
            p.life = p.maxLife = rng.range(0.22, 0.48);
            p.size = rng.chance(0.35) ? 2 : 1;
            int tone = rng.range(0, 3);
            if (tone == 0) {
                p.r = 158; p.g = 76; p.b = 38;
            } else if (tone == 1) {
                p.r = 118; p.g = 54; p.b = 30;
            } else {
                p.r = 192; p.g = 104; p.b = 52;
            }
            particles.add(p);
        }
    }

    public void emitDustBurst(double x, double y, int count, Rng rng) {
        for (int i = 0; i < count; i++) {
            double a = rng.range(0, Math.PI * 2);
            double spd = rng.range(18, 56);
            Particle p = new Particle();
            p.x = x + Math.cos(a) * 2;
            p.y = y + Math.sin(a) * 2;
            p.vx = Math.cos(a) * spd;
            p.vy = Math.sin(a) * spd * 0.7 - rng.range(4, 16);
            p.gravity = 32;
            p.life = p.maxLife = rng.range(0.30, 0.62);
            p.size = rng.chance(0.5) ? 2 : 1;
            p.r = 135; p.g = 86; p.b = 62;
            particles.add(p);
        }
    }

    public void emitSparks(double x, double y, double dirX, double dirY, int count, Rng rng) {
        double baseAngle = Math.atan2(dirY, dirX);
        for (int i = 0; i < count; i++) {
            double a = rng.chance(0.65) ? baseAngle + rng.range(-1.3, 1.3) : rng.range(0, Math.PI * 2);
            double spd = rng.range(45, 135);
            Particle p = new Particle();
            p.x = x;
            p.y = y;
            p.vx = Math.cos(a) * spd;
            p.vy = Math.sin(a) * spd - rng.range(10, 35);
            p.gravity = 160;
            p.life = p.maxLife = rng.range(0.16, 0.42);
            p.size = rng.chance(0.3) ? 2 : 1;
            p.glowing = true;
            if (rng.chance(0.35)) {
                p.r = 160; p.g = 238; p.b = 255;
            } else if (rng.chance(0.5)) {
                p.r = 255; p.g = 248; p.b = 195;
            } else {
                p.r = 255; p.g = 178; p.b = 64;
            }
            particles.add(p);
        }
    }

    public void emitShockwave(double x, double y, double maxRadius, double duration, Color color) {
        Shockwave s = new Shockwave();
        s.x = x;
        s.y = y;
        s.maxRadius = maxRadius;
        s.life = s.maxLife = duration;
        s.r = color.getRed();
        s.g = color.getGreen();
        s.b = color.getBlue();
        shockwaves.add(s);
    }

    /** Short 1-2 frame bright flash followed by a crimson after-flash. */
    public void triggerFlash(double whiteSec, double redSec) {
        whiteDuration = whiteSec;
        redDuration = redSec;
        flashTimer = whiteSec + redSec;
    }

    public void updateFlash(double dt) {
        if (flashTimer > 0) flashTimer = Math.max(0, flashTimer - dt);
    }

    public void update(double dt) {
        updateFlash(dt);
        Iterator<Particle> pit = particles.iterator();
        while (pit.hasNext()) {
            Particle p = pit.next();
            p.life -= dt;
            if (p.life <= 0) {
                pit.remove();
                continue;
            }
            p.vy += p.gravity * dt;
            p.vx *= Math.pow(0.25, dt);
            p.x += p.vx * dt;
            p.y += p.vy * dt;
        }
        Iterator<Shockwave> sit = shockwaves.iterator();
        while (sit.hasNext()) {
            Shockwave s = sit.next();
            s.life -= dt;
            if (s.life <= 0) sit.remove();
        }
    }

    /** Draws non-glowing particles (rust & dust) under the lighting pass. */
    public void renderWorld(Graphics2D g, int ox, int oy) {
        renderParticles(g, ox, oy, false);
    }

    /** Draws emissive sparks and shockwave rings over the darkness layer. */
    public void renderGlow(Graphics2D g, int ox, int oy) {
        if (!shockwaves.isEmpty()) {
            Stroke old = g.getStroke();
            g.setStroke(new BasicStroke(1.5f));
            for (Shockwave s : shockwaves) {
                double t = 1.0 - s.life / s.maxLife;
                double ease = 1.0 - Math.pow(1.0 - t, 2.2);
                int rad = Math.max(2, (int) Math.round(s.maxRadius * ease));
                int alpha = Math.max(0, Math.min(255, (int) (175 * (1.0 - t) * (1.0 - t))));
                int cx = (int) Math.round(s.x) - ox;
                int cy = (int) Math.round(s.y) - oy;
                g.setColor(new Color(s.r, s.g, s.b, alpha));
                g.drawOval(cx - rad, cy - (int) (rad * 0.72), rad * 2, (int) (rad * 1.44));
                int inner = (int) (rad * 0.68);
                if (inner > 3) {
                    g.setColor(new Color(255, 240, 200, alpha / 2));
                    g.drawOval(cx - inner, cy - (int) (inner * 0.72), inner * 2, (int) (inner * 1.44));
                }
            }
            g.setStroke(old);
        }
        renderParticles(g, ox, oy, true);
    }

    private void renderParticles(Graphics2D g, int ox, int oy, boolean glowing) {
        for (Particle p : particles) {
            if (p.glowing != glowing) continue;
            double frac = Math.max(0, p.life / p.maxLife);
            int a = (int) (255 * frac);
            int sx = (int) Math.round(p.x) - ox;
            int sy = (int) Math.round(p.y) - oy;
            g.setColor(new Color(p.r, p.g, p.b, a));
            g.fillRect(sx, sy, p.size, p.size);
            if (glowing && frac > 0.35) {
                g.setColor(new Color(p.r, p.g, p.b, a / 3));
                int tx = (int) Math.round(p.x - p.vx * 0.025) - ox;
                int ty = (int) Math.round(p.y - p.vy * 0.025) - oy;
                g.drawLine(tx, ty, sx, sy);
            }
        }
    }

    /** Renders the brief white-then-red impact flash across the whole screen. */
    public void renderScreenFlash(Graphics2D g) {
        if (flashTimer <= 0) return;
        double elapsed = (whiteDuration + redDuration) - flashTimer;
        if (elapsed < whiteDuration) {
            int a = (int) (210 * (1.0 - elapsed / whiteDuration * 0.3));
            g.setColor(new Color(255, 248, 232, Math.max(0, Math.min(255, a))));
        } else {
            double rt = (elapsed - whiteDuration) / Math.max(1e-6, redDuration);
            int a = (int) (145 * (1.0 - rt));
            g.setColor(new Color(235, 34, 28, Math.max(0, Math.min(255, a))));
        }
        g.fillRect(0, 0, Window.WIDTH, Window.HEIGHT);
    }
}
