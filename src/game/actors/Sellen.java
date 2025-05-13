package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.BuyAction;
import game.effects.instants.MaxHealthEffect;
import game.effects.instants.MaxStaminaEffect;
import game.effects.instants.SpawnBeetleEffect;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;

public class Sellen extends NPC implements Attackable {
    private static final int BROADSWORD_PRICE = 100;
    private static final int DRAGONSLAYER_PRICE = 1500;

    public Sellen() { super("Sellen", 's', 150); };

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
        if (otherActor.getBalance() >= BROADSWORD_PRICE) {
            actions.add(new BuyAction(new Broadsword(BROADSWORD_PRICE), new MaxHealthEffect(20)));
        }
        if (otherActor.getBalance() >= DRAGONSLAYER_PRICE) {
            actions.add(new BuyAction(new DragonslayerGreatsword(DRAGONSLAYER_PRICE), new SpawnBeetleEffect()));
        }
        return actions;
    }
}
