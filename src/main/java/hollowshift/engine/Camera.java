package hollowshift.engine;

<<<<<<< HEAD
/** World-space camera centred on (x, y) with smoothing, zoom, rumble and directional shake. */
=======
/** World-space camera centred on (x, y) with smoothing and distance-attenuated shake. */
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
public final class Camera {
    public double x;
    public double y;
    private double shakeMagnitude;
    private double shakeTime;
    private double offX;
    private double offY;
<<<<<<< HEAD
    private double rumbleMagnitude;
    private double rumbleTime;
    private double rumblePhase;
    private double rumbleX;
    private double rumbleY;
    private double kickDirX;
    private double kickDirY;
    private double kickStrength;
    private double kickTime;
    private double kickDuration;
    private double kickOffX;
    private double kickOffY;
    private double zoom = 1.0;
    private double targetZoom = 1.0;
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    private final Rng rng = new Rng(7);

    // the followed point; the view is anchored to it at whole pixels (see left())
    private double targetX, targetY;

    public void snapTo(double tx, double ty) {
        x = targetX = tx;
        y = targetY = ty;
    }

    public void follow(double tx, double ty, double dt) {
        targetX = tx;
        targetY = ty;
        x = MathUtil.damp(x, tx, 0.004, dt);
        y = MathUtil.damp(y, ty, 0.004, dt);
    }

<<<<<<< HEAD
    public void setTargetZoom(double z) {
        targetZoom = MathUtil.clamp(z, 1.0, 1.35);
    }

    public double zoom() {
        return zoom;
    }

=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    /** Shake whose strength falls off with distance from the camera centre. */
    public void shakeFrom(double sx, double sy, double magnitude, double duration) {
        double d = Math.max(1, MathUtil.dist(x, y, sx, sy));
        double m = Math.min(magnitude / d * 10, 8);
        if (m < 0.5) return;
        shakeMagnitude = Math.max(shakeMagnitude, m);
        shakeTime = Math.max(shakeTime, duration);
    }

<<<<<<< HEAD
    /** Continuous low-frequency rumble while straining against heavy machinery. */
    public void rumble(double magnitude, double duration) {
        rumbleMagnitude = Math.max(rumbleMagnitude, magnitude);
        rumbleTime = Math.max(rumbleTime, duration);
    }

    /** Strong directional jolt along (dx, dy) followed by an underdamped recoil bounce. */
    public void directionalKick(double dx, double dy, double strength, double duration) {
        double len = Math.hypot(dx, dy);
        if (len < 1e-6) return;
        kickDirX = dx / len;
        kickDirY = dy / len;
        kickStrength = strength;
        kickDuration = duration;
        kickTime = 0;
    }

=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    public void update(double dt) {
        if (shakeTime > 0) {
            shakeTime -= dt;
            offX = rng.range(-shakeMagnitude, shakeMagnitude);
            offY = rng.range(-shakeMagnitude, shakeMagnitude);
            shakeMagnitude *= Math.pow(0.02, dt);
        } else {
            offX = offY = 0;
            shakeMagnitude = 0;
        }
<<<<<<< HEAD
        if (rumbleTime > 0) {
            rumbleTime -= dt;
            rumblePhase += dt * 44;
            double waveX = Math.sin(rumblePhase) * 0.72 + Math.cos(rumblePhase * 1.63) * 0.28;
            double waveY = Math.cos(rumblePhase * 0.91) * 0.72 + Math.sin(rumblePhase * 1.47) * 0.28;
            rumbleX = waveX * rumbleMagnitude;
            rumbleY = waveY * rumbleMagnitude;
            rumbleMagnitude *= Math.pow(0.05, dt);
        } else {
            rumbleX = rumbleY = 0;
            rumbleMagnitude = 0;
        }
        if (kickTime < kickDuration) {
            kickTime += dt;
            double env = Math.exp(-10.5 * kickTime) * Math.cos(25.0 * kickTime);
            kickOffX = kickDirX * kickStrength * env;
            kickOffY = kickDirY * kickStrength * env;
        } else {
            kickOffX = kickOffY = 0;
        }
        double zRate = targetZoom > zoom ? 0.04 : 0.008;
        zoom = MathUtil.damp(zoom, targetZoom, zRate, dt);
=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    }

    /**
     * Left edge of the view in world pixels. It is the rounded target plus the
     * rounded smoothing lag, so the followed entity (drawn at its rounded position)
     * keeps a fixed screen position frame to frame instead of jittering by a pixel.
     */
    public int left() {
<<<<<<< HEAD
        return (int) Math.round(targetX) + (int) Math.round(x - targetX + offX + rumbleX + kickOffX) - Window.WIDTH / 2;
    }

    public int top() {
        return (int) Math.round(targetY) + (int) Math.round(y - targetY + offY + rumbleY + kickOffY) - Window.HEIGHT / 2;
    }

    public double screenX(double wx) {
        return Window.WIDTH / 2.0 + (wx - left() - Window.WIDTH / 2.0) * zoom;
    }

    public double screenY(double wy) {
        return Window.HEIGHT / 2.0 + (wy - top() - Window.HEIGHT / 2.0) * zoom;
=======
        return (int) Math.round(targetX) + (int) Math.round(x - targetX + offX) - Window.WIDTH / 2;
    }

    public int top() {
        return (int) Math.round(targetY) + (int) Math.round(y - targetY + offY) - Window.HEIGHT / 2;
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    }

    public boolean visible(double wx, double wy, double margin) {
        return wx > left() - margin && wx < left() + Window.WIDTH + margin
                && wy > top() - margin && wy < top() + Window.HEIGHT + margin;
    }
}
