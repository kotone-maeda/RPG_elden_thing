package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.behaviours.FollowBehaviour;
import game.behaviours.WanderBehaviour;

public class GoldenBeetle extends NPC {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';
    private static final int EGG_PRODUCTION_INTERVAL = 5;
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;
    private static final int FOLLOW_BEHAVIOUR_PRIORITY = 998;

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
        this.addCapability(Ability.ATTACKABLE);
        this.addCapability(Ability.FOLLOWABLE);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
        behaviours.put(FOLLOW_BEHAVIOUR_PRIORITY, new FollowBehaviour());
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        actions.add(new ConsumeAction(this, 15, 1000)); // Heal 15 HP and grant 1000 runes

        return actions;
    }
}
