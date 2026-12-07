package hollowshift.entity;

<<<<<<< HEAD
import hollowshift.ai.Noise;
import hollowshift.engine.Lang;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Stroke;

/** Final-shift breaker lever: hold to force past rusted resistance. Very loud. */
public final class Lever extends Fixture implements Interactable, LightSource {
    public static final double HOLD_TIME = 2.1;
    private static final Color HOUSING = new Color(80, 84, 92);
    private static final Color SLOT = new Color(36, 36, 42);
    private static final Color OUTLINE = new Color(14, 12, 16);
    private static final Color ARM = new Color(176, 178, 186);

    private boolean pulled;
    private boolean pulling;
    private double tension;
    private double visualAngle;
    private double impactGlow;
    private double rustTimer;
    private double creakTimer;
=======
import hollowshift.engine.Lang;
import hollowshift.ai.Noise;

/** Final-shift breaker lever: hold to pull. Very loud. */
public final class Lever extends Fixture implements Interactable {
    private boolean pulled;
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0

    public Lever(double x, double y) {
        super(x, y);
    }

    public boolean isPulled() {
        return pulled;
    }

<<<<<<< HEAD
    public boolean isPulling() {
        return pulling && !pulled;
    }

    public double tension() {
        return tension;
    }

    public double visualAngle() {
        return visualAngle;
    }

=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    @Override
    protected String sprite() {
        return pulled ? "lever_1" : "lever_0";
    }

    @Override
    public String prompt(Player p) {
        return pulled ? null : Lang.t("prompt.lever");
    }

    @Override
    public boolean canInteract(Player p) {
        return !pulled;
    }

    @Override
    public double holdTime() {
<<<<<<< HEAD
        return HOLD_TIME;
    }

    @Override
    public double initialHoldProgress() {
        return tension;
    }

    /**
     * Mechanical resistance curve:
     * 0.00..0.30: initial slack gives easily (0 -> 0.34)
     * 0.30..0.78: rusted mid-stroke jam slows progress heavily (0.34 -> 0.54)
     * 0.78..1.00: tipping point breaks loose and slams to the latch (0.54 -> 1.00)
     */
    @Override
    public double resistanceProgress(double raw) {
        double t = Math.max(0, Math.min(1, raw));
        if (t < 0.30) {
            double u = t / 0.30;
            return 0.34 * (1.0 - (1.0 - u) * (1.0 - u));
        }
        if (t < 0.78) {
            double u = (t - 0.30) / 0.48;
            return 0.34 + 0.20 * (0.65 * u + 0.35 * u * u);
        }
        double u = (t - 0.78) / 0.22;
        return 0.54 + 0.46 * Math.pow(u, 1.85);
    }

    @Override
    public void onHold(Player p, double rawProgress, double dt) {
        if (pulled) return;
        pulling = true;
        tension = Math.max(0, Math.min(1, rawProgress));
        visualAngle = resistanceProgress(tension);

        // Low-frequency rumble ramps up as resistance builds
        double rumble = 0.35 + 1.95 * tension;
        world.camera.rumble(rumble, 0.08);

        boolean jammed = tension >= 0.26 && tension <= 0.80;
        rustTimer -= dt;
        if (rustTimer <= 0) {
            rustTimer = jammed ? 0.07 : 0.14;
            world.effectsVfx.emitRust(x, y - 5, 0.6, jammed ? 2 : 1, world.rng);
            if (tension > 0.65 && world.rng.chance(0.45)) {
                world.effectsVfx.emitSparks(x, y - 6, 0.8, -0.3, 2, world.rng);
            }
        }

        creakTimer -= dt;
        if (creakTimer <= 0) {
            creakTimer = jammed ? 0.34 : 0.52;
            world.audio.playAt("lever_creak", x, y, 420, 0.45 + 0.35 * tension, jammed ? 0.85 : 1.05);
        }
    }

    @Override
    public void onHoldEnd(Player p) {
        pulling = false;
        creakTimer = 0;
    }

    @Override
    public void update(double dt) {
        if (!pulled && !pulling && tension > 0) {
            tension = Math.max(0, tension - dt * 1.8);
            visualAngle = resistanceProgress(tension);
        }
        if (impactGlow > 0) impactGlow = Math.max(0, impactGlow - dt * 1.9);
=======
        return 2.0;
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    }

    @Override
    public void interact(Player p) {
<<<<<<< HEAD
        if (pulled) return;
        pulled = true;
        pulling = false;
        tension = 1.0;
        visualAngle = 1.0;
        impactGlow = 1.0;
        p.triggerPullSlam();

        world.audio.playAt("lever_slam", x, y, 1200, 1.0, 1.0);
        world.audio.playAt("surge", x, y, 2000, 0.8, 1);
        world.audio.playAt("power_on", x, y, 800, 1, 0.8);
        world.emitNoise(Noise.machine(x, y, 520));
        world.objectives().onLeverPulled();

        boolean allPulled = true;
        for (Lever l : world.entitiesOf(Lever.class)) {
            if (!l.isPulled()) {
                allPulled = false;
                break;
            }
        }
        world.triggerBreakerImpact(x, y, 0.85, 0.52, allPulled);
    }

    @Override
    public void render(Graphics2D g, int ox, int oy) {
        int sx = (int) Math.round(x) - ox;
        int sy = (int) Math.round(y) - oy;
        int boxX = sx - 4;
        int boxY = sy - 5;

        // Metal breaker box housing
        g.setColor(HOUSING);
        g.fillRect(boxX, boxY, 8, 10);
        g.setColor(SLOT);
        g.fillRect(sx - 1, boxY + 1, 2, 6);
        g.setColor(OUTLINE);
        g.drawRect(boxX, boxY, 7, 9);

        // Pilot light on housing
        Color led = pulled ? new Color(120, 255, 140)
                : pulling ? new Color(255, 195, 70)
                : new Color(230, 60, 50);
        g.setColor(led);
        g.fillRect(sx - 3, boxY + 1, 2, 2);

        // Rotating iron lever arm: -128 deg (up-left) -> +52 deg (down-right)
        double jitter = (pulling && tension >= 0.26 && tension <= 0.80)
                ? Math.sin(world.time * 58) * 0.06
                : 0;
        double rad = Math.toRadians(-128.0 + 180.0 * visualAngle) + jitter;
        double pivotX = sx;
        double pivotY = sy - 3;
        int tipX = (int) Math.round(pivotX + Math.cos(rad) * 8.0);
        int tipY = (int) Math.round(pivotY + Math.sin(rad) * 8.0);

        Stroke old = g.getStroke();
        g.setStroke(new BasicStroke(2.0f));
        g.setColor(ARM);
        g.drawLine((int) pivotX, (int) pivotY, tipX, tipY);
        g.setStroke(old);

        // Handle knob
        g.setColor(pulled ? new Color(120, 255, 140) : new Color(230, 60, 50));
        g.fillRect(tipX - 1, tipY - 1, 3, 3);
    }

    @Override
    public double lightX() {
        return x;
    }

    @Override
    public double lightY() {
        return y - 6;
    }

    @Override
    public double lightRadius() {
        if (impactGlow > 0) return 78 * impactGlow;
        return pulled ? 20 : 12;
    }

    @Override
    public double lightIntensity() {
        if (impactGlow > 0) return 0.95 * impactGlow;
        return pulled ? 0.35 : 0.2;
    }

    @Override
    public Color lightTint() {
        if (impactGlow > 0) return new Color(180, 235, 255, 95);
        return pulled ? new Color(100, 255, 130, 50) : new Color(255, 55, 45, 45);
=======
        pulled = true;
        world.audio.playAt("surge", x, y, 2000, 0.8, 1);
        world.audio.playAt("power_on", x, y, 800, 1, 0.8);
        world.camera.shakeFrom(x, y, 40, 0.5);
        world.emitNoise(Noise.machine(x, y, 520));
        world.objectives().onLeverPulled();
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    }
}
