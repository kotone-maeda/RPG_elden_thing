package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.OmenSheep;

/**
 * Class representing a egg for omen sheep.
 *
 * @author Maeda Kotone
 */
public class OmenSheepEgg extends Egg{
    private int turnsOnGround;
    /** How much stamina is restored when eaten. */
    private final int staminaRestored = 10;

    /**
     * Constructor.
     */
    public OmenSheepEgg() {
        super("Omen Sheep Egg");
    }

    /**
     * This is called when this is consumed.
     * @param actor The actor who is consuming it.
     * @param map   The map (in case you need to drop/spawn something).
     * @return  A description for display.
     */
    @Override
    public String consume(Actor actor, GameMap map){
        actor.removeItemFromInventory(this);
        int current = actor.getAttribute(BaseActorAttributes.STAMINA);
        int max     = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);
        int restore = Math.min(staminaRestored, max - current);
        if (restore > 0) {
            actor.modifyAttribute(
                    BaseActorAttributes.STAMINA,
                    ActorAttributeOperations.INCREASE,
                    restore
            );
        }
        return String.format("%s eats the %s and restores %d stamina.",
                actor, this, restore);
    }

    /**
     * Reset the turns on ground when this is in the actor's inventory.
     *
     * @param currentLocation The location of the actor carrying this Item.
     * @param actor The actor carrying this Item.
     */
    @Override
    public void tick(Location currentLocation, Actor actor) {
        turnsOnGround = 0;
    }

    /**
     * Called each turn this egg remains on the ground.
     * Only on the *third* map‐tick does it remove itself and call hatch.
     */
    @Override
    public void tick(Location location) {
        turnsOnGround++;
        if (turnsOnGround > 3) {
            OmenSheep baby = new OmenSheep();
            if(location.canActorEnter(baby)){
                location.removeItem(this);
                location.addActor(baby);
            }
            else
            {
                for(Exit exit: location.getExits())
                {
                    Location destination = exit.getDestination();
                    if(destination.canActorEnter(baby))
                    {
                        destination.removeItem(this);
                        destination.addActor(baby);
                        break;
                    }
                }
            }
        }
    }
}
