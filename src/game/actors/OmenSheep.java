package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.Curable;
import game.actions.CureAction;
import game.behaviours.WanderBehaviour;
import game.effects.RotEffect;
import game.grounds.InheritreeCrop;
import game.items.OmenSheepEgg;

/**
 * Omen Sheep: can be cured by the Talisman to grow Inheritrees around it,
 * has a rot timer after which it is removed, and now also lays eggs every 7 turns.
 */
public class OmenSheep extends NPC implements Curable, Attackable {

    private static final int ROT_TURNS = 15;
    private static final int HIT_POINTS = 75;
    private static final char DISPLAY_CHAR = 'm';
    private final RotEffect rotEffect;

    /** Counter for egg production: lays an egg every 7 turns */
    private int eggCounter = 0;

    public OmenSheep() {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS);
        this.rotEffect = new RotEffect(ROT_TURNS, this);
        this.addCapability(Status.ROTTING);
        this.addStatusEffect(rotEffect);
        this.addCapability(Ability.CURABLE);
        behaviours.put(999, new WanderBehaviour());
    }

    @Override
    public String toString() {
        return String.format(
                "%s (%d/%d HP) (Rotting: %d/%d turns)",
                name,
                getAttribute(BaseActorAttributes.HEALTH),
                getAttributeMaximum(BaseActorAttributes.HEALTH),
                rotEffect.getTurnsRemaining(),
                ROT_TURNS
        );
    }

    /**
     * Each turn, lay an egg if it's the 7th turn, then perform normal behaviors.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // 1) lay an egg every 7 turns
        eggCounter++;
        if (eggCounter % 7 == 0) {
            Location here = map.locationOf(this);
            here.addItem(new OmenSheepEgg());
        }
        // 2) delegate to NPC’s playTurn (which returns an Action)
        return super.playTurn(actions, lastAction, map, display);
    }


    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                Location targetLocation = map.locationOf(this);
                actions.add(new CureAction(this, direction, targetLocation));
            }
        }

        return actions;
    }

    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.getGround().canActorEnter(this)) {
                adjacent.setGround(new InheritreeCrop());
            }
        }
        return String.format("%s cures %s, causing Inheritrees to grow around it!", actor, this);
    }

    @Override
    public String onAttacked(Actor attacker, Weapon weapon, GameMap map) {
        String result = weapon.attack(attacker, this, map);
        if (getAttribute(BaseActorAttributes.HEALTH) <= 0) {
            result += "\n" + unconscious(attacker, map);
        }
        return result;
    }
}
