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
import game.actions.Attackable;
import game.actions.ListenAction;
import game.actions.Listenable;
import game.behaviours.BeserkBehaviour;
import game.behaviours.WanderBehaviour;
import game.behaviours.conditions.Compare;
import game.behaviours.conditions.HPcondition;
import game.weapons.BareFist;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Guts extends NPC implements Attackable, Listenable {

        private static List<String> monologues = Arrays.asList(
                "RAAAAGH!",
                "I’LL CRUSH YOU ALL!"
        );

        private Random randomMonologue = new Random();

        private static final int BESERK_BEHAVIOUR_PRIORITY = 1;
        private static final int WANDER_BEHAVIOUR_PRIORITY = 999;

        /**
         * Constructor for NPCs without stamina
         *
         * @author Adrian B.
         */
        public Guts() {
            super("Guts", 'g', 500);
            this.addCapability(Status.HOSTILE_TO_ENEMY);
            this.addCapability(Ability.ATTACKABLE);
            behaviours.put(WANDER_BEHAVIOUR_PRIORITY, new WanderBehaviour());
            behaviours.put(BESERK_BEHAVIOUR_PRIORITY, new BeserkBehaviour(new HPcondition(50, Compare.MORE_THAN)));
            this.setIntrinsicWeapon(new BareFist());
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
        public String sayMonologue(Actor actor, Location location) {
            if (actor.getAttribute(BaseActorAttributes.HEALTH) < 50) {
                monologues.add("WEAK! TOO WEAK TO FIGHT ME!");
            }
            return monologues.get(randomMonologue.nextInt(monologues.size()));
        }
    }

