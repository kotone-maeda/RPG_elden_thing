package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class representing a wall that cannot be entered by any actor.
 * @author Riordan D. Alfredo
 */
public class Wall extends Ground {

    /**
     * Constructor for the Wall.
     * Initializes the wall with its display character and name.
     */
    public Wall() {
        super('#', "Wall");
    }

    /**
     * Determines if an actor can enter this wall.
     * Walls cannot be entered by any actor.
     * @param actor the Actor trying to enter
     * @return false, as no actor can enter a wall
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
