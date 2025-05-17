// File: game/actors/Player.java
package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Ability;
import game.Status;
import game.weapons.BareFist;

/**
 * Class representing the Player (“Farmer”).
 * <p>
 * The Farmer no longer loses stamina automatically each turn.
 * Stamina changes only via specific actions (e.g., eating an egg).
 * </p>
 */
public class Player extends Actor implements Attackable {
    private int runes = 0;

    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hit points
     * @param stamina     Player's starting number of stamina points
     */
    public Player(String name, char displayChar, int hitPoints, int stamina) {
        super(name, displayChar, hitPoints);
        // Seed the STAMINA attribute at exactly the passed-in value (e.g. 200)
        this.addAttribute(BaseActorAttributes.STAMINA, new BaseActorAttribute(stamina));
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.ATTACKABLE);
        this.setIntrinsicWeapon(new BareFist());
    }

    /**
     * Add runes to the player's balance
     * @param amount the amount of runes to add
     */
    public void addRunes(int amount) {
        this.runes += amount;
    }

    /**
     * Get the player's current rune balance
     * @return the number of runes the player has
     */
    public int getBalance() {
        return this.runes;
    }

    /**
     * Determines what action the Player should take on its turn.
     * <ul>
     *   <li>Handles any multi-turn actions,</li>
     *   <li>Then shows the menu for player input.</li>
     * </ul>
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn actions
        if (lastAction != null && lastAction.getNextAction() != null) {
            return lastAction.getNextAction();
        }
        // Show the menu for this turn
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Returns a collection of actions that can be performed on the Player.
     * (Cure logic unchanged.)
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        for (Item item : this.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                Location currentLocation = map.locationOf(this);
                for (Exit exit : currentLocation.getExits()) {
                    Location adjacent = exit.getDestination();
                    boolean curableActor = adjacent.containsAnActor()
                            && adjacent.getActor().hasCapability(Ability.CURABLE);
                    boolean curableGround = adjacent.getGround().hasCapability(Ability.CURABLE);
                    if (curableActor || curableGround) {
                        ActionList cureActions = curableActor
                                ? adjacent.getActor().allowableActions(this, direction, map)
                                : adjacent.getGround().allowableActions(this, adjacent, direction);
                        if (cureActions.size() > 0) {
                            actions.add(cureActions.get(0));
                        }
                    }
                }
            }
        }
        return actions;
    }

    /**
     * Returns a string representation of the Player, including health and stamina.
     */
    @Override
    public String toString() {
        return String.format("%s (HP: %s/%s, Stamina: %s/%s, Runes: %s)", name,
                getAttribute(BaseActorAttributes.HEALTH),
                getAttributeMaximum(BaseActorAttributes.HEALTH),
                getAttribute(BaseActorAttributes.STAMINA),
                getAttributeMaximum(BaseActorAttributes.STAMINA),
                this.getBalance());
    }

    /**
     * Called when this player is attacked.
     */
    @Override
    public String onAttacked(Actor attacker, Weapon weapon, GameMap map) {
        String result = weapon.attack(attacker, this, map);
        if (getAttribute(BaseActorAttributes.HEALTH) <= 0) {
            result += "\n" + unconscious(attacker, map);
        }
        return result;
    }
}
