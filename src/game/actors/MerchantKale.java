package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.BuyAction;
import game.behaviours.WanderBehaviour;
import game.effects.instants.AddStaminaEffect;
import game.effects.instants.MaxStaminaEffect;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import game.actions.ListenAction;


public class MerchantKale extends NPC implements Attackable, Listenable {
    private static final int BROADSWORD_PRICE = 150;
    private static final int DRAGONSLAYER_PRICE = 1700;
    private static final int WANDER_BEHAVIOUR_PRIORITY = 999;

    private static final List<String> monologues = Arrays.asList(
            "A merchant’s life is a lonely one. But the roads… they whisper secrets to those who listen."
    );

    private Random randomMonologue = new Random();

    public MerchantKale() { 
        super("Merchant Kale", 'k', 200);
        this.addCapability(Ability.ATTACKABLE);
        behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
    };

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
        actions.add(new ListenAction(this));

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actions.add(new AttackAction(this, direction));
        }

        if (otherActor.getBalance() >= BROADSWORD_PRICE) {
            actions.add(new BuyAction(new Broadsword(BROADSWORD_PRICE), List.of(new MaxStaminaEffect(30))));
        }
        if (otherActor.getBalance() >= DRAGONSLAYER_PRICE) {
            actions.add(new BuyAction(new DragonslayerGreatsword(DRAGONSLAYER_PRICE), List.of(new AddStaminaEffect(20))));
        }
        return actions;
    }
    public String sayMonologue(Actor actor, Location location) {
        if (actor.getBalance() < 500) {
            monologues.add("Ah, hard times, I see. Keep your head low and your blade sharp.");
        }
        else if (actor.getItemInventory().isEmpty()){
            monologues.add("Not a scrap to your name? Even a farmer should carry a trinket or two.");
        } else if (location.getGround().hasCapability(Ability.CURABLE)){
            monologues.add("Rest by the flame when you can, friend. These lands will wear you thin.");
        }
        return monologues.get(randomMonologue.nextInt(monologues.size()));

    }
}
