package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;

public class BeserkBehaviour implements Behaviour {

    @Override
    public Action getAction(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);

        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.containsAnActor()) {
                Actor target = adjacent.getActor();
                if (target != null && target != actor && target.getAttribute(BaseActorAttributes.HEALTH) > 50) {
                    return new AttackAction(target, exit.getName());
                }
            }

        }
        return new DoNothingAction();
    }
}
