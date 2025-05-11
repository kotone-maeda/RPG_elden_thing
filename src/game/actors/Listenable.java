package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public interface Listenable {
    String sayMonologue(Actor actor, Location location);
}
