package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.NPC;
import game.items.Egg;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class representing an action to produce.
 *
 * @author Maeda Kotone
 */
public class ProduceAction extends Action {
    private Producible producible;

    /**
     * Constructor with an egg product.
     *
     */
    public ProduceAction(Producible producible) {
        this.producible = producible;
    }

    /**
     * Invokes the producer to create a new entity on the map.
     *
     * @param actor the {@link Actor} performing this action
     * @param map   the {@link GameMap} in which production takes place
     * @return a string describing the result of the production
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        boolean canProduce = true;
        canProduce = producible.produce(actor, map);
        if(canProduce){
            return actor + " produced " + producible;
        }
        return actor + " could not produce.";
    }

    /**
     * A menu description shown when the player is choosing an action.
     *
     * @param actor the {@link Actor} to whom the menu is shown
     * @return a brief description of this action for display in menus
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces " + producible;
    }
}
