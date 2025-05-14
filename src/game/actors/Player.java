package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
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
 * Class representing the Player.
 * @author Adrian Kristanto
 */
public class Player extends Actor implements Attackable {
    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param stamina     Player's starting number of stamina points
     */
    public Player(String name, char displayChar, int hitPoints, int stamina) {
        super(name, displayChar, hitPoints);
        this.addAttribute(BaseActorAttributes.STAMINA, new BaseActorAttribute(stamina));
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.ATTACKABLE);
        this.setIntrinsicWeapon(new BareFist());
    }

    /**
     * Determines what action the Player should take on its turn.
     * Handles multi-turn actions and shows the menu for player input.
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map the map containing the Actor
     * @param display the object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Returns a collection of actions that can be performed on the Player.
     * Adds cure actions if the player has an item with CAN_CURE capability.
     * @param otherActor the Actor that might be performing an action
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return A collection of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        
        // Check if player has an item with CAN_CURE capability
        for (Item item : this.getItemInventory()) {
            if (item.hasCapability(Ability.CAN_CURE)) {
                // Add cure actions for curable grounds and NPCs
                Location currentLocation = map.locationOf(this);
                for (Exit exit : currentLocation.getExits()) {
                    Location adjacent = exit.getDestination();
                    // Check for curable NPCs and grounds
                    if ((adjacent.containsAnActor() && adjacent.getActor().hasCapability(Ability.CURABLE)) ||
                        adjacent.getGround().hasCapability(Ability.CURABLE)) {
                        ActionList cureActions = adjacent.containsAnActor() ? 
                            adjacent.getActor().allowableActions(this, direction, map) :
                            adjacent.getGround().allowableActions(this, adjacent, direction);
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
     * @return a string describing the Player's current state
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
     * Called when this player is attacked
     * @param attacker the actor performing the attack
     * @param weapon the weapon used in the attack
     * @param map the game map
     * @return a description of what happened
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
