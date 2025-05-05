package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Ability;
import game.Curable;
import game.actions.UseTalismanAction;
import game.status.Status;

/**
 * A class representing a blight covering the ground of the valley.
 * @author Adrian Kristanto
 * Modified by: Maeda Kotone
 */
public class Blight extends Ground implements Curable {
    public Blight() {
        super('x', "Blight");
        this.addCapability(Status.CURSED);
    }

    @Override
    public void cure(Actor actor, Location currentLocation) {
        currentLocation.setGround(new Soil());
    }

    /**
     * Returns an empty Action list.
     *
     * @param actor     the Actor acting
     * @param location  the current Location
     * @param direction the direction of the Ground from the Actor
     * @return a new, empty collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if(actor.hasCapability(Ability.CURE))
        {
            actions.add(new UseTalismanAction(this, location, direction, 50));
        }
        return actions;
    }
}
