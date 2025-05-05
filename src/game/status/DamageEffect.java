package game.status;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing damage effect.
 *
 * @author Maeda Kotone
 */
public class DamageEffect extends StatusEffect {
    private int points;

    /**
     * Constructor.
     * @param name  The name of this damage effect.
     * @param points    The points to damage an actor in each turn.
     */
    public DamageEffect(String name, int points) {
        super(name);
        this.points = points;
    }

    @Override
    public void tick(Location location, Actor actor)
    {
        actor.hurt(points);
    }
}
