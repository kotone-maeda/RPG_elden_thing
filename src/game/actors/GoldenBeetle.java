package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.Attributes;
import game.actions.Consumable;
import game.actions.ConsumeAction;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.behaviours.conditions.SurroundingHatchCondition;
import game.behaviours.conditions.TurnsProduceCondition;
import game.items.Egg;

public class GoldenBeetle extends NPC implements Consumable {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';
    private static final int EGG_PRODUCTION_INTERVAL = 5;
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;
    private static final int FOLLOW_BEHAVIOUR_PRIORITY = 998;
    private static final int PRODUCE_BEHAVIOUR_PRIORITY = 997;

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
        this.addCapability(Ability.ATTACKABLE);
        this.addAttribute(Attributes.TURNS, new BaseActorAttribute(999));
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.UPDATE, 0);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
        behaviours.put(FOLLOW_BEHAVIOUR_PRIORITY, new FollowBehaviour());
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.INCREASE, 1);
        Egg egg = new Egg("Golden Beetle Egg", new GoldenBeetle(), new SurroundingHatchCondition(Status.CURSED), 15, 0);
        behaviours.put(PRODUCE_BEHAVIOUR_PRIORITY, new ProduceBehaviour(egg, new TurnsProduceCondition(EGG_PRODUCTION_INTERVAL)));
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }
        actions.add(new ConsumeAction(this));

        return actions;
    }

    @Override
    public String consume(Actor actor, GameMap map) {
        actor.heal(15);
        actor.addBalance(1000);
        map.removeActor(this);
        return this + " was consumed. ";
    }
}
