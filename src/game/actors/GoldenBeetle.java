package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.displays.Display;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.items.Egg;

import java.util.Random;
import java.util.List;

public class GoldenBeetle extends NPC implements EggBased {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';
    private static final int EGG_PRODUCTION_INTERVAL = 5;
    private int turnsSinceLastEgg = 0;
    private Actor followedActor = null;
    private final Random random = new Random();

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
        this.addCapability(Ability.ATTACKABLE);
        this.addCapability(Ability.FOLLOWABLE);
    }

    @Override
    public boolean canHatch(Location currentLocation, int turnsOnGround) {
        // Check if there are any cursed entities (like Blight) in the surroundings
        for (Exit exit : currentLocation.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.getGround().hasCapability(Status.CURSED)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hatch(Location currentLocation) {
        if (canHatch(currentLocation, 0)) {
            currentLocation.addActor(new GoldenBeetle());
            return true;
        }
        return false;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Location currentLocation = map.locationOf(this);

        // Check if it's time to produce an egg - this takes priority over following
        turnsSinceLastEgg++;
        if (turnsSinceLastEgg >= EGG_PRODUCTION_INTERVAL) {
            turnsSinceLastEgg = 0;
            Egg egg = new Egg("Golden Egg", 'e', 0, 20); // 0 health increase, 20 stamina
            egg.addPossibleBaby(1, this);
            currentLocation.addItem(egg);
            return new DoNothingAction();
        }

        // Only follow if not producing an egg
        if (followedActor != null && map.contains(followedActor)) {
            Location targetLocation = map.locationOf(followedActor);
            if (!isAdjacent(currentLocation, targetLocation)) {
                return getMoveActionTowards(targetLocation, map);
            }
        } else {
            // Look for a followable actor in surroundings
            for (Exit exit : currentLocation.getExits()) {
                Location adjacent = exit.getDestination();
                if (adjacent.containsAnActor() && adjacent.getActor().hasCapability(Ability.FOLLOWABLE)) {
                    followedActor = adjacent.getActor();
                    break;
                }
            }

            // If no actor to follow, wander randomly
            if (followedActor == null) {
                return getRandomMoveAction(map);
            }
        }

        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        // Allow consumption if the actor is the Player
        if (otherActor.hasCapability(Status.PLAYER)) {
            actions.add(new ConsumeAction(this, 15, 1000)); // Heal 15 HP and grant 1000 runes
        }

        return actions;
    }

    private Action getMoveActionTowards(Location target, GameMap map) {
        Location currentLocation = map.locationOf(this);
        int dx = target.x() - currentLocation.x();
        int dy = target.y() - currentLocation.y();

        // Determine the best direction to move
        String direction = "";
        String hotKey = "";
        if (dx > 0) {
            direction = "East";
            hotKey = "6";
        } else if (dx < 0) {
            direction = "West";
            hotKey = "4";
        } else if (dy > 0) {
            direction = "South";
            hotKey = "2";
        } else if (dy < 0) {
            direction = "North";
            hotKey = "8";
        }

        // Find the exit in that direction
        for (Exit exit : currentLocation.getExits()) {
            if (exit.getName().equals(direction)) {
                return exit.getDestination().getMoveAction(this, direction, hotKey);
            }
        }

        return new DoNothingAction();
    }

    private Action getRandomMoveAction(GameMap map) {
        Location currentLocation = map.locationOf(this);
        List<Exit> exits = currentLocation.getExits();
        if (!exits.isEmpty()) {
            Exit randomExit = exits.get(random.nextInt(exits.size()));
            return randomExit.getDestination().getMoveAction(this, randomExit.getName(), randomExit.getHotKey());
        }
        return new DoNothingAction();
    }

    private boolean isAdjacent(Location loc1, Location loc2) {
        int dx = Math.abs(loc1.x() - loc2.x());
        int dy = Math.abs(loc1.y() - loc2.y());
        return dx <= 1 && dy <= 1;
    }
}
