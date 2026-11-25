package hollowshift.ai;

import java.util.ArrayList;
import java.util.List;

// Mechanism to queue noise
public final class NoiseBus {
    private final List<Noise> current = new ArrayList<>();
    private double loudestRecent;

    public void emit(Noise n) {
        current.add(n);
        if (n.fromPlayer()) loudestRecent = Math.max(loudestRecent, n.radius());
    }

    public double loudestRecent() {
        return loudestRecent;
    }

    public void decay(double dt) {
        loudestRecent = Math.max(0, loudestRecent - 260 * dt);
    }

    public void clear() {
        current.clear();
    }

    public List<Noise> thisTick() {
        return current;
    }
}
