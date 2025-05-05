package game.items.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PlantAction;
import game.status.Ability;

/**
 * Class representing Inheritree seed that an actor can pick up and drop.
 *
 * @author Maeda Kotone
 */
public class InheritreeSeed extends Seed {
    private static final char ALLOWED_GROUND = 'x';
    private static final int DAMAGE_POINT_WHEN_PLANTING = 25;
    /***
     * Constructor.
     */
    public InheritreeSeed() {
        super("Inheritree Seed", DAMAGE_POINT_WHEN_PLANTING);
    }

    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();
        if(location.getGround().getDisplayChar() == ALLOWED_GROUND)
        {
            if(location.containsAnActor() && location.getActor().hasCapability(Ability.PLANT))
            {
                actions.add(new PlantAction(this, location));
            }
        }
        return actions;
    }

    @Override
    public Plant getPlant(Actor planter, Location location) {
        return new Inheritree(planter, location);
    }
}
