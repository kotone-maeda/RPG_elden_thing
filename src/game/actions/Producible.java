package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for entities that can produce a product.
 */
public interface Producible {
    /**
     * Returns true if the producible entity can produce, false otherwise.
     * @param map   the map the entity is on
     * @return  True if the producible entity can produce, false otherwise
     */
    boolean canProduce(GameMap map);

    /**
     * Called when this producible entity produce.
     * @param map   the map the entity is on
     * @return  The product produced from this. null if this did not produce any products.
     */
    GameEntity produce(GameMap map);
}
