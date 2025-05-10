package game.actors;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Curable;
import game.actions.CureAction;
import game.actions.Producible;
import game.behaviours.ProduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.effects.RotEffect;
import game.grounds.InheritreeCrop;
import game.items.Egg;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;
import game.Ability;
import game.Status;

/**
 * An Omen Sheep:
 * <ul>
 *   <li>Rots away after a fixed number of turns,</li>
 *   <li>Can be cured to spawn Inheritree crops,</li>
 *   <li>Lays an {@link Egg} every seven turns.</li>
 * </ul>
 *
 * Implements {@link Producible} so that the generic ProduceBehaviour can schedule egg‐laying.
 * Implements {@link Curable} to support curing and {@link Attackable} for combat.
 *
 * @author Jun Li
 */
public class OmenSheep extends NPC implements Curable, Attackable, Producible {

    private static final int ROT_TURNS = 15;
    private static final int HIT_POINTS = 75;
    private static final char DISPLAY_CHAR = 'm';

    private final RotEffect rotEffect;
    private int turnCounter = 0;

    public OmenSheep() {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS);
        rotEffect = new RotEffect(ROT_TURNS, this);
        addCapability(Status.ROTTING);
        addStatusEffect(rotEffect);
        addCapability(Ability.CURABLE);

        // Wander at priority 999, produce eggs at 998
        behaviours.put(998, new ProduceBehaviour(this));
        behaviours.put(999, new WanderBehaviour());
    }

    @Override
    public String toString() {
        return String.format("%s (%d/%d HP) (Rotting: %d/%d)",
                name,
                getAttribute(BaseActorAttributes.HEALTH),
                getAttributeMaximum(BaseActorAttributes.HEALTH),
                rotEffect.getTurnsRemaining(),
                ROT_TURNS);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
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
    public String cure(GameMap map, Location location, Actor actor) {
        for (var exit : location.getExits()) {
            var dest = exit.getDestination();
            if (dest.getGround().canActorEnter(this)) {
                dest.setGround(new InheritreeCrop());
            }
        }
        return String.format("%s cures %s, Inheritrees sprout!", actor, this);
    }

    /**
     * Every seven turns, this will be called by ProduceBehaviour to lay an egg.
     */
    @Override
    public boolean canProduce(GameMap map) {
        return (++turnCounter % 7) == 0;
    }

    @Override
    public GameEntity produce(GameMap map) {
        Egg egg = new Egg();
        map.locationOf(this).addItem(egg);
        return egg;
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
