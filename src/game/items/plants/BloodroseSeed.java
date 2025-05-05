package game.items.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Ability;
import game.actions.PlantAction;

/**
 * Class representing Blood rose seed that an actor can pick up and drop.
 *
 * @author Maeda Kotone
 */
public class BloodroseSeed extends Seed {
    private static final char ALLOWED_GROUND = '.';
    private static final int DAMAGE_POINT_WHEN_PLANTING = 75;

    /***
     * Constructor.
     */
    public BloodroseSeed() {
        super("Blood Rose Seed", DAMAGE_POINT_WHEN_PLANTING);
    }

    @Override
    public Plant getPlant(Actor planter, Location location) {
        return new Bloodrose(this.toString(), planter, location);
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
}
