package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Status;
import game.actions.AttackAction;
import game.actors.GameCapabilities;
import game.actors.NPC;
import game.behaviours.AttackBehaviour;
import game.behaviours.GrowBehaviour;
import java.util.Random;

/**
 * The Bed of Chaos boss. It grows a tree and attacks the player.
 * @author Jun Li
 */
public class BedOfChaos extends NPC {
    private TreePart rootPart;
    private final Random rng;

    /**
     * Constructor.
     *
     * @param name display name of the boss
     */
    public BedOfChaos(String name) {
        super(name, 'T', 1000);
        this.rootPart = null;
        this.rng = new Random();
        this.addCapability(GameCapabilities.BED_OF_CHAOS);
        this.behaviours.put(1, new AttackBehaviour());
        this.behaviours.put(2, new GrowBehaviour());
    }

    /**
     * Returns a collection of actions that can be performed on the Bed of Chaos.
     * Allows players to attack the Bed of Chaos.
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
        return actions;
    }

    /**
     * Returns a string representation of the Bed of Chaos.
     *
     * @return a string in the format "Bed of Chaos (current/max)"
     */
    @Override
    public String toString() {
        return String.format("%s (%d/%d)", 
            this.name, 
            this.getAttribute(BaseActorAttributes.HEALTH),
            this.getAttributeMaximum(BaseActorAttributes.HEALTH));
    }

    /**
     * Returns the root part of the tree.
     *
     * @return the root part
     */
    public TreePart getRootPart() {
        return this.rootPart;
    }

    /**
     * Sets the root part of the tree.
     *
     * @param rootPart the new root part
     */
    public void setRootPart(TreePart rootPart) {
        this.rootPart = rootPart;
    }

    /**
     * Returns the random number generator.
     *
     * @return the RNG
     */
    public Random getRng() {
        return this.rng;
    }
}
