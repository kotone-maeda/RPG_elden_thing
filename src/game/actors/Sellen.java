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
import game.actions.CureAction;
import game.actions.ListenAction;
import game.behaviours.WanderBehaviour;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Sellen extends NPC implements Attackable, Listenable{

    private static final List<String> monologues = Arrays.asList(
            "The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.",
            "You sense it too, don’t you? The Glintstone hums, even now."
    );

    private Random randomMonologue = new Random();

    /**
     * Constructor for NPCs without stamina
     *
     * @param name        Name to call the NPC in the UI
     * @param displayChar Character to represent the NPC in the UI
     * @param hitPoints   NPC's starting number of hitpoints
     */
    public Sellen(String name, char displayChar, int hitPoints) {
        super(name, displayChar, 150);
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
    public String sayMonologue(Actor actor) {
        return monologues.get(randomMonologue.nextInt(monologues.size()));
    }
}
