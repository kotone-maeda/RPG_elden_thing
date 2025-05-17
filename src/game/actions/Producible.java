package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Producible {
    boolean produce(Actor producer, GameMap map);
}
