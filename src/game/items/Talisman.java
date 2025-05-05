package game.items;

import edu.monash.fit2099.engine.items.Item;
import game.Ability;

/**
 * A class representing a Talisman that an actor can pick up and drop.
 * The Talisman has the ability to cure certain entities in the game.
 * @author Adrian Kristanto
 * @author Brian Wu
 * Edited by Brian Wu to add the ability to show this can cure entities.
 */
public class Talisman extends Item {
    /**
     * Constructor for the Talisman.
     * Initializes the talisman with its name, display character, and adds the CAN_CURE capability.
     */
    public Talisman() {
        super("Talisman", 'o', true);
        this.addCapability(Ability.CAN_CURE);
    }
}
