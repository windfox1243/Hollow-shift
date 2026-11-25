package hollowshift.ai;

import hollowshift.entity.Creature;
import hollowshift.game.World;

// Strategy pattern
public interface Sense {
    void update(Creature self, World world, double dt);
}
