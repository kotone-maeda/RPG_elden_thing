package game.items.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.status.DamageEffect;

import java.util.HashSet;
import java.util.Set;

/**
 * Class representing Blood rose that an actor cannot pick up and drop.
 * @author Maeda Kotone
 */
public class Bloodrose extends Plant{
    private static final char DISPLAY_CHAR = 'w';
    /***
     * Constructor.
     * @param name the name of this Item
     */
    public Bloodrose(String name, Actor actor, Location location) {
        super(name, DISPLAY_CHAR);
        plantedByActor(actor, location);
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
                if(!getAffectedActors().containsKey(actor))
                {
                    DamageEffect damageEffect = new DamageEffect("Damage effect by " + this, 5);
                    addAffectedActor(actor, damageEffect);
                    actor.addStatusEffect(damageEffect);
                }
            }
        }

        Set<Actor> toRemove = new HashSet<>(this.getAffectedActors().keySet());
        toRemove.removeAll(currentlyNearby); // affectedActors - currentlyNearby

        for (Actor actor : toRemove) {
            StatusEffect statusEffect = getAffectedActors().get(actor);
            actor.removeStatusEffect(statusEffect);
            removeAffectedActor(actor);
        }
    }

    @Override
    public void plantedByActor(Actor actor, Location currentLocation) {
        actor.hurt(5);
    }
}
