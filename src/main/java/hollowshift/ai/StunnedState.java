package hollowshift.ai;

import hollowshift.entity.Creature;

// Recover after being hit 
public final class StunnedState extends CreatureState {
<<<<<<< HEAD
    private double t;

    public StunnedState() {
        this(2.0);
    }

    public StunnedState(double duration) {
        this.t = duration;
    }
=======
    private double t = 2.0;
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0

    @Override
    public void update(Creature c, double dt) {
        t -= dt;
        if (t <= 0) c.setState(new InvestigateState(c.world().player.x, c.world().player.y));
    }

    @Override
    public String name() {
        return "stunned";
    }

    @Override
    public boolean isBusy() {
        return true;
    }
}
