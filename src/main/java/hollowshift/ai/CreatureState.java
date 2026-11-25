package hollowshift.ai;

import hollowshift.entity.Creature;

public abstract class CreatureState {
    public void enter(Creature c) {
    }

    public abstract void update(Creature c, double dt);

    public abstract String name();

    public boolean isChase() {
        return false;
    }

    // ignore stimuli
    public boolean isBusy() {
        return false;
    }
}
