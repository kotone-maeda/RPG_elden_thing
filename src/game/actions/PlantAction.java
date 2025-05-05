package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Seed;

/**
 * An Action to plant a seed in the ground.
 * Planting a seed consumes stamina from the actor and places the seed in the ground.
 */
public class PlantAction extends Action {
    private final Seed seed;

    /**
     * Constructor for the PlantAction.
     * @param seed the seed to be planted
     */
    public PlantAction(Seed seed) {
        this.seed = seed;
    }

    /**
     * Executes the plant action, consuming stamina and planting the seed.
     * @param actor the Actor performing the action
     * @param map the GameMap containing the Actor
     * @return a string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Consume stamina
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, seed.getStaminaCost());

        Location currentLocation = map.locationOf(actor);
        actor.removeItemFromInventory(seed);
        seed.plant(currentLocation);
        seed.bloom(currentLocation);
        return menuDescription(actor);
    }

    /**
     * Returns a description of the plant action for the menu.
     * @param actor the Actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s plants the %s (consumes %s stamina)", actor, seed, seed.getStaminaCost());
    }
}
