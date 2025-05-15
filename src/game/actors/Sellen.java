package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.BuyAction;
import game.actions.CureAction;
import game.effects.instants.*;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.weapons.Katana;
import java.util.List;
import game.actions.CureAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Sellen extends NPC implements Attackable, Listenable{
    private static final int BROADSWORD_PRICE = 100;
    private static final int DRAGONSLAYER_PRICE = 1500;
    private static final int KATANA_PRICE = 500;

    private static final List<String> monologues = Arrays.asList(
            "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
            "You sense it too, don’t you? The Glintstone hums, even now."
    );

    private Random randomMonologue = new Random();

    /**
     * Constructor for NPCs without stamina
     *
     */
    public Sellen() {
        super("Sellen", 's', 150);
        this.addCapability(Ability.ATTACKABLE); 
        behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Returns a collection of actions that can be performed on the Spirit Goat.
     * @param otherActor the Actor that might be performing an action
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }
        actions.add(new ListenAction(this));

        return actions;
    }


    @Override
    public String onAttacked(Actor attacker, Weapon weapon, GameMap map) {
        String result = weapon.attack(attacker, this, map);
        if (getAttribute(BaseActorAttributes.HEALTH) <= 0) {
            result += "\n" + unconscious(attacker, map);
        }
        return result;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }

        if (otherActor.getBalance() >= BROADSWORD_PRICE) {
            actions.add(new BuyAction(new Broadsword(BROADSWORD_PRICE), List.of(new MaxHealthEffect(20))));
        }
        if (otherActor.getBalance() >= DRAGONSLAYER_PRICE) {
            actions.add(new BuyAction(new DragonslayerGreatsword(DRAGONSLAYER_PRICE), List.of(new SpawnNpcEffect(new GoldenBeetle()))));
        }
        if (otherActor.getBalance() >= KATANA_PRICE) {
            actions.add(new BuyAction(new Katana(KATANA_PRICE), List.of(new SpawnNpcEffect(new OmenSheep()), new AddHealthEffect(10), new MaxStaminaEffect(20))));
        }
        return actions;
    }
    public String sayMonologue(Actor actor, Location location) {
        return monologues.get(randomMonologue.nextInt(monologues.size()));
    }
}
