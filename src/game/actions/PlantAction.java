package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.plants.Seed;

/**
 * Class representing an action to plant plants.
 * @author Maeda Kotone
 */
public class PlantAction extends Action implements StaminaConsuming{
    /**
     * The seed to be planted
     */
    private Seed seed;

    /**
     * The location to be planted on.
     */
    private Location location;

    /**
     * Constructor.
     *
     * @param seed  The seed to be planted
     * @param location  The seed to be planted
     */
    public PlantAction(Seed seed, Location location){
        this.seed = seed;
        this.location = location;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        location.removeItem(seed);
        location.addItem(seed.getPlant(actor, location));
        damageActor(actor, seed.getDamagePointWhenPlanted());
        return menuDescription(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " plants " + seed;
    }

    @Override
    public void damageActor(Actor actor, int stamina) {
        if(actor.hasAttribute(BaseActorAttributes.STAMINA))
        {
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, stamina);
        }
    }
}
