package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public interface InstantEffect {
    void apply(GameMap map, Location location, Actor actor);
}
