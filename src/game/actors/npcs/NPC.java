package game.actors.npcs;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Ability;
import game.Curable;
import game.status.Status;
import game.actions.AttackAction;
import game.actions.DieAction;
import game.actions.UseTalismanAction;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing NPC.
 *
 * @author Maeda Kotone
 */
public abstract class NPC extends Actor implements Curable {
    private Map<Integer, Behaviour> behaviours = new HashMap<>();

    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the display
     * @param hitPoints   the Actor's starting hit points
     */
    public NPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if(this.hasCapability(Status.EPHEMERAL))
        {
            reduceTurns(map);
            if (!map.contains(this)) {
                return new DieAction();
            }
        }
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    // Default cure function.
    @Override
    public void cure(Actor actor, Location currentLocation) {
        Integer max = this.getAttributeMaximum(BaseActorAttributes.HEALTH);
        this.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.UPDATE, max);
    }

    /**
     * Returns a new collection of the Actions that the otherActor can do to the current Actor.
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction  String representing the direction of the other Actor
     * @param map        current GameMap
     * @return A collection of Actions.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if(otherActor.hasCapability(Ability.CURE))
        {
            actions.add(new UseTalismanAction(this, map.locationOf(this), direction,0));
        }
        if(otherActor.hasCapability(Status.HOSTILE_TO_ENEMY))
        {
            actions.add(new AttackAction(this, direction, otherActor.getIntrinsicWeapon()));
        }
        return actions;
    }

    /**
     * Function to add behaviour to this NPC.
     * @param behaviour The behaviour to add.
     */
    public void addBehaviour(Behaviour behaviour)
    {
        this.behaviours.put(this.behaviours.size(), behaviour);
    }

    /**
     * Function to reduce life turns for ephemeral NPC.
     * @param map   The game map where this is at.
     */
    public void reduceTurns(GameMap map) {
        this.modifyAttribute(NPCAttributes.TURNS, ActorAttributeOperations.DECREASE, 1);
        if(this.getAttribute(NPCAttributes.TURNS) <= 0)
        {
            this.unconscious(map);
        }
    }
}
