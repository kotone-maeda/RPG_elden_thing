package game.items;

import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Consumable;
import game.actions.ConsumeAction;
import game.actors.EggBased;
import game.actors.GoldenBeetle;
import game.actors.OmenSheep;

import java.util.HashMap;
import java.util.Map;

/**
 * Class representing Egg.
 * This class can hatch into different types of creatures based on the conditions.
 *
 * @author Jun Li
 * Modified By: Maeda Kotone
 * Modified By:Navjyot Singh
 */
public class Egg extends Item implements Consumable {
    private int turnsOnGround;
    private final int healthIncrease;
    private final int staminaRestored;
    /**
     *
     */
    protected Map<Integer, EggBased> babies = new HashMap<>();

    /**
     * Constructor for Egg
     * @param name display name (e.g. "Golden Egg")
     * @param displayChar character to display the egg
     * @param healthIncrease amount of maximum health increased when consumed
     * @param staminaRestored amount of stamina restored when consumed
     */
    public Egg(String name, char displayChar, int healthIncrease, int staminaRestored) {
        super(name, displayChar, true);
        this.healthIncrease = healthIncrease;
        this.staminaRestored = staminaRestored;
    }

    /** Keep the default PickUpAction on the ground. */
    @Override
    public ActionList allowableActions(Location location) {
        return super.allowableActions(location);
    }

    /** In inventory, add the eat‐egg action. */
    @Override
    public ActionList allowableActions(Actor actor, GameMap map) {
        ActionList actions = super.allowableActions(actor, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    /**
     * Eat the egg, removing it and restoring up to {@code staminaRestored}.
     * It doesn't matter who lays this eggs.
     */
    @Override
    public String consume(Actor actor, GameMap map) {
        actor.removeItemFromInventory(this);
        StringBuilder result = new StringBuilder();

        // Apply health increase if any
        if (healthIncrease > 0) {
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healthIncrease);
            result.append(String.format("%s eats the %s and increases their maximum health by %d points.",
                    actor, this, healthIncrease));
        }

        // Apply stamina restoration if any
        if (staminaRestored > 0) {
            int current = actor.getAttribute(BaseActorAttributes.STAMINA);
            int max = actor.getAttributeMaximum(BaseActorAttributes.STAMINA);
            int restore = Math.min(staminaRestored, max - current);
            if (restore > 0) {
                actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, restore);
                if (result.length() > 0) {
                    result.append(" ");
                }
                result.append(String.format("Restores %d stamina.", restore));
            }
        }

        return result.toString();
    }

    @Override
    public void tick(Location currentLocation, Actor actor) {
        turnsOnGround = 0;
        tryHatch(currentLocation);
    }

    @Override
    public void tick(Location currentLocation) {
        turnsOnGround++;
        tryHatch(currentLocation);
    }

    /**
     * To hatch the egg into any of its possible babies
     * @param currentLocation the current location of the egg
     */
    private void tryHatch(Location currentLocation) {
        for(EggBased baby: babies.values()) {
            if(baby.canHatch(currentLocation, turnsOnGround)) {
                if(baby.hatch(currentLocation)) {
                    currentLocation.removeItem(this);
                    break;
                }
            }
        }
    }

    /**
     * Add a possible baby that can hatch from this egg
     * @param priority the priority of this baby (lower number = higher priority)
     * @param baby the baby that can hatch
     */
    public void addPossibleBaby(int priority, EggBased baby) {
        babies.put(priority, baby);
    }
}
