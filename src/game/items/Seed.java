package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Ability;
import game.actions.PlantAction;
import game.grounds.Crop;

/**
 * Abstract base class for seeds that can be planted in the game.
 * Seeds can be planted on plantable ground and will grow into crops.
 */
public abstract class Seed extends Item {
    /** The stamina cost to plant this seed */
    protected final int staminaCost;

    /**
     * Constructor for a seed.
     * @param name the name of the seed
     * @param staminaCost the stamina cost to plant this seed
     */
    public Seed(String name, int staminaCost) {
        super(name, '*', true);
        this.staminaCost = staminaCost;
    }

    /**
     * Returns a list of actions that can be performed on this seed.
     * Adds a PlantAction if the ground is plantable and the actor has enough stamina.
     * @param owner the Actor that owns this seed
     * @param map the GameMap containing the Actor
     * @return a list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        Location actorLocation = map.locationOf(owner);

        // Only add PlantAction if the ground is plantable AND actor has enough stamina
        if (actorLocation.getGround().hasCapability(Ability.PLANTABLE) &&
            owner.getAttribute(BaseActorAttributes.STAMINA) >= staminaCost) {
            actions.add(new PlantAction(this));
        }
        
        return actions;
    }

    /**
     * Plants this seed at the given location
     * @param location the location to plant the seed
     */
    public void plant(Location location) {
        this.portable = false;
        location.addItem(this);
        onPlant(location);
    }

    /**
     * Called when the seed is planted. Override this method to add special effects.
     * @param location the location where the seed was planted
     */
    protected void onPlant(Location location) {}

    /**
     * Creates the crop that this seed will grow into
     * @return the crop to be planted
     */
    protected abstract Crop createCrop();

    /**
     * Blooms this seed into its corresponding crop
     * @param location the location where the seed is planted
     */
    public void bloom(Location location) {
        location.removeItem(this);
        location.setGround(createCrop());
    }

    /**
     * Get the required stamina cost to plant the seed
     * @return integer representing the cost
     */
    public int getStaminaCost() {
        return staminaCost;
    }
}