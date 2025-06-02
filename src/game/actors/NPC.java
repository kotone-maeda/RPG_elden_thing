package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Status;
import game.behaviours.strategies.BehaviourStrategy;
import game.behaviours.strategies.BehaviourStrategyType;
import game.effects.HealthEffect;

import java.util.HashMap;
import java.util.Map;

/**
 * Abstract base class for non-player characters in the game.
 * Provides common functionality for NPCs including behavior management and turn execution.
 */
public abstract class NPC extends Actor {
    /**
     * Map of behaviors for this NPC, keyed by priority.
     * Higher priority behaviors are checked first during turn execution.
     */
    protected Map<Integer, Behaviour> behaviours = new HashMap<>();
    private BehaviourStrategyType strategy;

    /**
     * Constructor for NPCs without stamina
     * STANDARD behaviour strategy type
     * @param name Name to call the NPC in the UI
     * @param displayChar Character to represent the NPC in the UI
     * @param hitPoints NPC's starting number of hitpoints
     */
    public NPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.ALIVE);
        this.addStatusEffect(new HealthEffect());
        this.strategy = BehaviourStrategyType.STANDARD;
    }

    /**
     * Constructor for NPCs without stamina
     * CUSTOM behaviour strategy type.
     * @param name Name to call the NPC in the UI
     * @param displayChar Character to represent the NPC in the UI
     * @param hitPoints NPC's starting number of hitpoints
     */
    public NPC(String name, char displayChar, int hitPoints, BehaviourStrategyType strategy) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.ALIVE);
        this.addStatusEffect(new HealthEffect());
        this.strategy = strategy;
    }

    /**
     * Determines what action the NPC should take on its turn.
     * Checks if the NPC is conscious and executes behaviors in priority order.
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map the map containing the Actor
     * @param display the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns a string representation of the NPC, including its name and current health.
     * @return a string describing the NPC
     */
    @Override
    public String toString() {
        return String.format("%s (HP: %s/%s)", name, getAttribute(BaseActorAttributes.HEALTH), getAttributeMaximum(BaseActorAttributes.HEALTH));
    }
}
