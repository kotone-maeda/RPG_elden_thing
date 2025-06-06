// src/game/actors/bedofchaos/BedOfChaos.java
package game.actors.bedofchaos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * BedOfChaos boss.  Holds HP and a tree of parts (Branch/Leaf).
 * playTurn(...) simply iterates through a List<Behaviour> in priority order.
 * No attack/grow logic here—those live in AttackBehaviour and GrowBehaviour.
 */
public class BedOfChaos extends Actor {

    static final int MAX_HP = 1000;

    // package‐private so behaviours in the same package can read/write them
    int hitPoints;
    TreePart rootPart;

    // random source for both behaviours
    final Random rng = new Random();

    // List of behaviours in priority order: attack first, then grow
    private final List<edu.monash.fit2099.engine.actors.Behaviour> behaviours = new ArrayList<>();

    /** Constructor registers the two behaviours. */
    public BedOfChaos(String name) {
        super(name, 'T', MAX_HP);
        this.hitPoints = MAX_HP;
        this.rootPart = null;

        // register AttackBehaviour first, then GrowBehaviour
        behaviours.add(new AttackBehaviour());
        behaviours.add(new GrowBehaviour());
    }

    /**
     * playTurn simply iterates through behaviours and returns the first non-null Action.
     * If all behaviours return null, returns DoNothingAction.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (edu.monash.fit2099.engine.actors.Behaviour b : behaviours) {
            Action a = b.getAction(this, map);
            if (a != null) {
                return a;
            }
        }
        return new DoNothingAction();
    }

    /** menuDescription shows name, HP, and node count. */

    public String menuDescription(Actor other) {
        return name + " (HP: " + hitPoints + ", Nodes: " + countNodes(rootPart) + ")";
    }

    private int countNodes(TreePart part) {
        if (part == null) {
            return 0;
        }
        int count = 1;
        for (TreePart child : part.getChildren()) {
            count += countNodes(child);
        }
        return count;
    }

    /** Allows external code (e.g. status prints) to read current HP. */
    public int getHitPoints() {
        return hitPoints;
    }
}
