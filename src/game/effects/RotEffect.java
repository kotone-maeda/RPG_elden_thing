package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Location;
import game.Status;

/**
 * A status effect that causes an actor to rot over time
 */
public class RotEffect extends StatusEffect {
    private int turnsRemaining;
    private final int totalTurns;
    private final Actor actor;

    /**
     * Constructor
     * @param totalTurns the total number of turns before the actor rots
     * @param actor the actor that can rot
     */
    public RotEffect(int totalTurns, Actor actor) {
        super("Rotting");
        this.totalTurns = totalTurns;
        this.turnsRemaining = totalTurns;
        this.actor = actor;
    }

    /**
     * Called each turn to update the rot effect
     * @param location the location of the actor
     * @param actor the actor with the rot effect
     */
    @Override
    public void tick(Location location, Actor actor) {
        if (actor.hasCapability(Status.ROTTING)) {
            turnsRemaining--;
            if (turnsRemaining <= 0) {
                actor.removeCapability(Status.ROTTING);
                actor.unconscious(location.map());
                actor.removeStatusEffect(this);
            }
        }
    }

    /**
     * Get the number of turns remaining before the actor rots
     * @return the number of turns remaining
     */
    public int getTurnsRemaining() {
        return turnsRemaining;
    }

    /**
     * Reset the rot timer to the total number of turns
     */
    public void resetTimer() {
        turnsRemaining = totalTurns;
    }

    /**
     * Returns a string representation of the rot effect
     * @return a string showing the name and turns remaining
     */
    @Override
    public String toString() {
        return String.format("%s (%d/%d turns remaining)", "Rotting", turnsRemaining, totalTurns);
    }
}