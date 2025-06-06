package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.GameCapabilities;

/**
 * AttackBehavior:
 *  - If a Player is in an adjacent square (Manhattan distance = 1),
 *    return an AttackAction against that player.
 *  - Otherwise, return null (so GrowBehaviour can run next).
 *
 * Player detection is done via actor.hasCapability(GameCapabilities.PLAYER),
 * not via getDisplayChar() or instanceof.
 */
public class AttackBehaviour implements BossBehaviour {

    @Override
    public Action getAction(BedOfChaos boss, GameMap map, Display display) {
        Location bossLocation = map.locationOf(boss);
        for (Exit exit : bossLocation.getExits()) {
            Location adjacent = exit.getDestination();
            Actor actor = adjacent.getActor();
            if (actor != null && actor.hasCapability(GameCapabilities.PLAYER)) {
                // Player is adjacent; let BedOfChaos create an attack
                return boss.createAttack(actor);
            }
        }
        return null;
    }
}
