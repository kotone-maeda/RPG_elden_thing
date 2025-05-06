package game.actors;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Producible {
    boolean canProduce(GameMap map);
    GameEntity produce(GameMap map);
}
