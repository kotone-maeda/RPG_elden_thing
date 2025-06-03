package game.actors.bedofchaos;

import java.util.Random;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;

import game.actions.AttackAction;

/**
 * BedOfChaos Boss:
 *  - If the player is at distance == 1, call bossAttack(); otherwise call bossGrow(display).
 *  - In bossAttack(...), first compute bonus = (rootPart == null ? 0 : rootPart.getAttackBonus()),
 *    then totalDamage = baseDamage + bonus.
 */
public class BedOfChaos extends Actor {

    private static final int MAX_HP = 1000;
    private int hitPoints;
    private TreePart rootPart;
    private final double baseDamage = 25.0;
    private final double hitChance = 0.75;
    private final Random rng = new Random();

    public BedOfChaos(String name) {
        super(name, 'T', MAX_HP);
        this.hitPoints = MAX_HP;
        this.rootPart = null;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Actor player = findPlayerNearby(map);
        if (player != null) {
            return bossAttack(player, map);
        } else {
            bossGrow(display);
            return new DoNothingAction();
        }
    }

    /**
     * Use the exits from the boss’s current location to check if any adjacent tile contains the player.
     */
    private Actor findPlayerNearby(GameMap map) {
        Location bossLoc = map.locationOf(this);
        for (Exit exit : bossLoc.getExits()) {
            Location destination = exit.getDestination();
            Actor actor = destination.getActor();
            if (actor != null && actor.getDisplayChar() == '@') {
                return actor;
            }
        }
        return null;
    }

    private Action bossAttack(Actor target, GameMap map) {
        int bonus = (rootPart == null ? 0 : rootPart.getAttackBonus());
        int totalDamage = (int) (baseDamage + bonus);

        if (rng.nextDouble() <= hitChance) {
            Weapon w = new Weapon() {
                @Override
                public String attack(Actor attacker, Actor targetActor, GameMap gameMap) {
                    targetActor.hurt(totalDamage);
                    return String.format("%s smacks %s for %d damage", attacker, targetActor, totalDamage);
                }
            };
            return new AttackAction(target, "", w);
        } else {
            return new DoNothingAction();
        }
    }

    private void bossGrow(Display display) {
        display.println(String.format("Bed of Chaos (%d/%d) is growing...", hitPoints, MAX_HP));

        if (rootPart == null) {
            if (rng.nextBoolean()) {
                rootPart = new Branch();
                display.println("it grows a Branch...");
            } else {
                rootPart = new Leaf();
                display.println("it grows a Leaf...");
            }
        }
        else {

            rootPart.grow(rng);

            if (rng.nextBoolean()) {
                TreePart newChild = rng.nextBoolean() ? new Branch() : new Leaf();
                if (rootPart instanceof AbstractTreePart) {
                    ((AbstractTreePart) rootPart).addChild(newChild);
                    if (newChild instanceof Branch) {
                        display.println("it grows a Branch...");
                    } else {
                        display.println("it grows a Leaf...");
                    }
                } else {
                    Branch virtRoot = new Branch();
                    virtRoot.addChild(rootPart);
                    virtRoot.addChild(newChild);
                    rootPart = virtRoot;
                    display.println("it grows a Branch...");
                    if (newChild instanceof Branch) {
                        display.println("it grows a Branch...");
                    } else {
                        display.println("it grows a Leaf...");
                    }
                }
            }
        }

        int totalHeal = computeTotalHeal(rootPart);
        hitPoints = Math.min(hitPoints + totalHeal, MAX_HP);

        if (totalHeal > 0) {
            display.println(String.format("%s (%d/%d) is healed", name, hitPoints, MAX_HP));
        }
    }

    /**
     * Recursively accumulate healAmount() from this node and all its descendants.
     */
    private int computeTotalHeal(TreePart part) {
        if (part == null) return 0;
        int sum = part.healAmount();
        if (part instanceof AbstractTreePart) {
            for (TreePart child : ((AbstractTreePart) part).children) {
                sum += computeTotalHeal(child);
            }
        }
        return sum;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public String menuDescription(Actor other) {
        return name + " (HP: " + hitPoints + ", Nodes: " + countNodes(rootPart) + ")";
    }

    private int countNodes(TreePart part) {
        if (part == null) return 0;
        int count = 1;
        if (part instanceof AbstractTreePart) {
            for (TreePart child : ((AbstractTreePart) part).children) {
                count += countNodes(child);
            }
        }
        return count;
    }
}
