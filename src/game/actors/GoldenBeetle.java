package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Ability;
import game.Status;
import game.actions.AttackAction;

public class GoldenBeetle extends NPC {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
        this.addCapability(Ability.ATTACKABLE);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }

        return actions;
    }
}
