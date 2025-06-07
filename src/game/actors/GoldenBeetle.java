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
import game.behaviours.strategies.BehaviourStrategy;
import game.behaviours.strategies.StandardBehaviourStrategy;
import game.items.Egg;

/**
 * A Golden Beetle that can:
 * 1. Wander around the map
 * 2. Follow other actors with the FOLLOWABLE capability
 * 3. Produce eggs every 5 turns that hatch into new beetles when near cursed ground
 * 4. Be consumed to heal the consumer and increase their balance
 * 
 * @author Brian Wu
 */
public class GoldenBeetle extends NPC implements Consumable {
    /** The base hit points of the Golden Beetle */
    private static final int HIT_POINTS = 25;
    /** The display character for the Golden Beetle */
    private static final char DISPLAY_CHAR = 'b';
    /** The number of turns between egg production */
    private static final int EGG_PRODUCTION_INTERVAL = 5;
    /** The priority for the wander behaviour */
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;
    /** The priority for the follow behaviour */
    private static final int FOLLOW_BEHAVIOUR_PRIORITY = 998;
    /** The priority for the produce behaviour */
    private static final int PRODUCE_BEHAVIOUR_PRIORITY = 997;

    /**
     * Constructor for the Golden Beetle with a behaviour strategy.
     * Initializes the beetle with its name, display character, and hit points.
     * Sets up basic behaviours (wander and follow) and initializes the turn counter.
     * @param strategy  The behaviour strategy.
     */
    public GoldenBeetle(BehaviourStrategy strategy) {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS, strategy);
        this.addCapability(Ability.ATTACKABLE);
        this.addAttribute(Attributes.TURNS, new BaseActorAttribute(999));
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.UPDATE, 0);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
        behaviours.put(FOLLOW_BEHAVIOUR_PRIORITY, new FollowBehaviour());
    }

    /**
     * Constructor without a behaviour strategy.
     */
    public GoldenBeetle(){
        this(new StandardBehaviourStrategy());
    }

    /**
     * Determines what action the Golden Beetle should take on its turn.
     * Increments the turn counter and creates a new egg with produce behaviour.
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map the map containing the Actor
     * @param display the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.INCREASE, 1);
        Egg egg = new Egg("Golden Beetle Egg", new GoldenBeetle(getStrategy()), new SurroundingHatchCondition(Status.CURSED), 0, 20);
        behaviours.put(PRODUCE_BEHAVIOUR_PRIORITY, new ProduceBehaviour(egg, new TurnsProduceCondition(EGG_PRODUCTION_INTERVAL)));
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Returns a collection of actions that can be performed on the Golden Beetle.
     * Allows hostile actors to attack and any actor to consume the beetle.
     *
     * @param otherActor the Actor that might be performing an action
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        actions.add(new ConsumeAction(this));

        return actions;
    }

    /**
     * Consumes the Golden Beetle, healing the consumer and increasing their balance.
     * Removes the beetle from the map after consumption.
     *
     * @param actor the Actor consuming the beetle
     * @param map the GameMap containing the beetle
     * @return a string describing the result of the consumption
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.heal(15);
        actor.addBalance(1000);
        map.removeActor(this);
        return this + " was consumed. ";
    }
}
