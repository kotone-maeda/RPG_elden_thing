package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An {@link Action} that causes a {@link Producible} to produce its product.
 * <p>
 * When executed, this action invokes the {@link Producible#produce(GameMap)}
 * method on the wrapped producer.  If the producer returns a non-null
 * {@link GameEntity}, this action reports that the actor produced that entity;
 * otherwise it reports that production failed.
 * </p>
 *
 * @see Producible
 * @see GameEntity
 * @author Jun Li
 */
public class ProduceAction extends Action {

    /** The object responsible for producing a new entity. */
    private final Producible producer;

    /**
     * Constructs a ProduceAction for the given producer.
     *
     * @param producer the {@link Producible} that will generate a new entity
     */
    public ProduceAction(Producible producer) {
        this.producer = producer;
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
        GameEntity baby = producer.produce(map);
        if (baby == null) {
            return actor + " could not produce.";
        }
        return actor + " produced " + baby + ".";
    }

    /**
     * A menu description shown when the player is choosing an action.
     *
     * @param actor the {@link Actor} to whom the menu is shown
     * @return a brief description of this action for display in menus
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces its offspring.";
    }
}
