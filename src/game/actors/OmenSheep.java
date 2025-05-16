package game.actors;

import java.util.function.Supplier;

import edu.monash.fit2099.engine.GameEntity;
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
import game.actions.Condition;
import game.actions.Curable;
import game.actions.CureAction;
import game.actions.EqualCondition;
import game.actions.ModCondition;
import game.actions.Producible;
import game.behaviours.ProduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.effects.RotEffect;
import game.grounds.InheritreeCrop;
import game.items.Egg;

/**
 * An Omen Sheep that:
 *  1. Rots away after a fixed number of turns,
 *  2. Can be cured to grow Inheritrees,
 *  3. Lays a generic {@link Egg} every seven turns,
 *     which hatches on its third ground‐tick.
 */
public class OmenSheep extends NPC
        implements Curable, Attackable, Producible {

    private static final int ROT_TURNS     = 15;
    private static final int HIT_POINTS    = 75;
    private static final char DISPLAY_CHAR = 'm';

    private final RotEffect rotEffect;
    private int turnCounter = 0;

    /** Lay only when turnCounter % 7 == 0 */
    private final Condition layCondition = new ModCondition(7);

    public OmenSheep() {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS);
        rotEffect = new RotEffect(ROT_TURNS, this);
        addCapability(Status.ROTTING);
        addStatusEffect(rotEffect);
        addCapability(Ability.CURABLE);

        // Priority 998 = egg-laying; 999 = wandering
        behaviours.put(998, new ProduceBehaviour(this));
        behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Curable: sprout Inheritrees around this sheep.
     */
    @Override
    public String cure(GameMap map, Location location, Actor actor) {
        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (dest.getGround().canActorEnter(this)) {
                dest.setGround(new InheritreeCrop());
            }
        }
        return String.format("%s cures %s, causing Inheritrees to grow!", actor, this);
    }

    /**
     * Producible: only ready when layCondition is true.
     */
    @Override
    public boolean canProduce(GameMap map) {
        return layCondition.test(turnCounter);
    }

    /**
     * Producible: lay a new, generic Egg on this tile
     * that hatches on its 3rd ground-turn and restores 10 stamina.
     */
    @Override
    public GameEntity produce(GameMap map) {
        Supplier<? extends Actor> spawner = OmenSheep::new;
        Egg egg = new Egg(
                "Omen Sheep Egg",
                '0',
                spawner,
                new EqualCondition(3),
                10
        );
        map.locationOf(this).addItem(egg);
        return egg;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction,
                           GameMap map, Display display) {

        turnCounter++;
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public ActionList allowableActions(Actor otherActor,
                                       String direction,
                                       GameMap map) {
        ActionList list = super.allowableActions(otherActor, direction, map);
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            list.add(new AttackAction(this, direction));
        }
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                list.add(new CureAction(this, direction, map.locationOf(this)));
            }
        }
        return list;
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
