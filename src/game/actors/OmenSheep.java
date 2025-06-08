package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.*;
import game.behaviours.ProduceBehaviour;
import game.behaviours.WanderBehaviour;
import game.behaviours.conditions.TurnsHatchCondition;
import game.behaviours.conditions.TurnsProduceCondition;
import game.behaviours.strategies.BehaviourStrategy;
import game.behaviours.strategies.StandardBehaviourStrategy;
import game.effects.RotEffect;
import game.grounds.InheritreeCrop;
import game.items.Egg;

/**
 * An Omen Sheep that:
 *  1. Rots away after a fixed number of turns,
 *  2. Can be cured to grow Inheritrees,
 *  3. Lays an {@link Egg} every seven turns,
 */
public class OmenSheep extends NPC
        implements Curable, Attackable{

    private static final int ROT_TURNS     = 15;
    private static final int HIT_POINTS    = 75;
    private static final char DISPLAY_CHAR = 'm';

    private final RotEffect rotEffect;

    /**
     * Constructor with Behaviour Strategy
     * @param strategy  The behaviour strategy.
     */
    public OmenSheep(BehaviourStrategy strategy) {
        super("Omen Sheep", DISPLAY_CHAR, HIT_POINTS, strategy);
        this.rotEffect = new RotEffect(ROT_TURNS, this);
        this.addCapability(Status.ROTTING);
        this.addStatusEffect(rotEffect);
        this.addCapability(Ability.CURABLE);
        this.addCapability(Ability.ATTACKABLE);
        this.addAttribute(Attributes.TURNS, new BaseActorAttribute(999));
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.UPDATE, 0);
        behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Constructor without Behaviour Strategy.
     * StandardBehaviourStrategy will be used for the behaviour strategy.
     */
    public OmenSheep(){
        this(new StandardBehaviourStrategy());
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

    @Override
    public Action playTurn(ActionList actions, Action lastAction,
                           GameMap map, Display display) {
        this.modifyAttribute(Attributes.TURNS, ActorAttributeOperations.INCREASE, 1);

        // Need egg updates.
        Egg egg = new Egg("Omen Sheep Egg", new OmenSheep(getStrategy()), new TurnsHatchCondition(3), 10, 0);
        behaviours.put(998, new ProduceBehaviour(egg, new TurnsProduceCondition(7)));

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
    public String cure(GameMap map, Location location, Actor actor) {
        for (Exit exit : location.getExits()) {
            Location dest = exit.getDestination();
            if (dest.getGround().canActorEnter(this)) {
                dest.setGround(new InheritreeCrop());
            }
        }
        return String.format("%s cures %s, causing Inheritrees to grow!", actor, this);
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
