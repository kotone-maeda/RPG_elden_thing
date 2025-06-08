package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.weapons.WeaponItem;

import java.util.List;

/**
 * An interface for items that can be crafted in the game.
 * Implementing classes define a crafting recipe (input items) and a resulting crafted item.
 *
 * @author Adrian Budiyuwono
 */
public interface Craftable {

    /**
     * Returns the list of items required to craft this item.
     *
     * @return a list of items that represent the crafting recipe
     */
    List<Item> getRecipe();

    /**
     * Returns the item that results from crafting using the specified recipe.
     *
     * @return a WeaponItem that is produced from crafting
     */
    WeaponItem getCraftedItem();
}
