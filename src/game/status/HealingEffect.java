package game.status;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing Healing effect.
 *
 * @author Maeda Kotone
 */
public class HealingEffect extends StatusEffect {
    private int points;

    /**
     * Constructor.
     * @param name  The name of this healing effect.
     * @param points    The points to heal an actor in tick.
     */
    public HealingEffect(String name, int points) {
        super(name);
        this.points = points;
    }

    @Override
    public void tick(Location location, Actor actor)
    {
        actor.heal(points);
        if(actor.hasAttribute(BaseActorAttributes.STAMINA))
        {
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, points);
        }
    }
}
