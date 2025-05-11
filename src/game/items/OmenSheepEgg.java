package game.items;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.OmenSheep;
import game.actions.EatEggAction;
import edu.monash.fit2099.engine.actions.ActionList;

/**
 * Omen Sheep Egg: hatches into a new Omen Sheep after 3 turns on the ground.
 * If picked up, it no longer hatches but can be eaten by the player.
 */
public class OmenSheepEgg extends Item {

    private int groundTurns = 0;

    public OmenSheepEgg() {
        super("Omen Sheep Egg", '0', true);
    }

    /**
     * Called each turn when the egg remains on the ground.
     * After 3 turns, attempts to hatch into an adjacent tile.
     */
    @Override
    public void tick(Location currentLocation) {
        groundTurns++;
        if (groundTurns < 3) {
            return;  // not yet ready to hatch
        }

        // 1. Remove the egg so it can't be picked up or tick again
        currentLocation.removeItem(this);

        // 2. Try each neighbouring location for an empty spot
        for (Exit exit : currentLocation.getExits()) {
            Location dest = exit.getDestination();
            // only hatch if there's no actor there already
            if (!dest.containsAnActor()) {
                dest.addActor(new OmenSheep());
                return;  // done hatching
            }
        }

        // 3. No free adjacent space found: egg simply disappears.
        //    (Alternatively, you could reset groundTurns and put the egg back:
        //     currentLocation.addItem(this);
        //     groundTurns = 0;
        //    )
    }

    /**
     * When on the ground, retains the default pick-up actions.
     */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /**
     * When in an actor's inventory, add an EatEggAction to the menu.
     */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new EatEggAction(this));
        return actions;
    }
}
