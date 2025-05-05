package game.items.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Soil;
import game.status.HealingEffect;
import game.status.Status;

import java.util.HashSet;
import java.util.Set;

/**
 * Class representing Inheritree that an actor cannot pick up and drop.
 *
 * @author Maeda Kotone
 */
public class Inheritree extends Plant{
    private static final char DISPLAY_CHAR = 't';
    /***
     * Constructor.
     */
    public Inheritree() {
        super("Inheritree", DISPLAY_CHAR);
    }

    /**
     * Constructor with actor who plant this and location where the actor plant.
     * @param planter   The actor who plant this.
     * @param location  The location where to plant this.
     */
    public Inheritree(Actor planter, Location location)
    {
        super("Inheritree", DISPLAY_CHAR);
        plantedByActor(planter, location);
    }

    @Override
    public void tick(Location currentLocation) {
        Set<Actor> currentlyNearby = new HashSet<>();
        for (Exit exit: currentLocation.getExits())
        {
            Location destination = exit.getDestination();
            if(destination.containsAnActor())
            {
                Actor actor = destination.getActor();
                currentlyNearby.add(actor);
                if(!this.getAffectedActors().containsKey(actor))
                {
                    HealingEffect healingEffect = new HealingEffect("Healing effect by " + this, 5);
                    this.addAffectedActor(actor, healingEffect);
                    actor.addStatusEffect(healingEffect);
                }
            }
        }

        Set<Actor> toRemove = new HashSet<>(this.getAffectedActors().keySet());
        toRemove.removeAll(currentlyNearby); // affectedActors - currentlyNearby

        for (Actor actor : toRemove) {
            StatusEffect statusEffect = getAffectedActors().get(actor);
            actor.removeStatusEffect(statusEffect);
            this.removeAffectedActor(actor);
        }
    }

    @Override
    public void plantedByActor(Actor planter, Location currentLocation) {
        for (Exit exit: currentLocation.getExits())
        {
            Location destination = exit.getDestination();
            if(destination.getGround().hasCapability(Status.CURSED))
            {
                destination.setGround(new Soil());
            }
        }
    }
}
