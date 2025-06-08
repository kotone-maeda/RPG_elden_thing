package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.items.Iron;
import game.items.Wood;
import game.weapons.IronSword;
import game.weapons.WeaponItem;

import java.util.List;

/**
 * Represents the crafting recipe for an IronSword
 * <p>
 * This class implements the Craftable interface and defines a fixed recipe
 * consisting of two Iron and one Wood to produce an IronSword.
 *
 * @author Adrian Budiyuwono
 */

public class IronSwordRecipe implements Craftable {

    @Override
    public List<Item> getRecipe() {
        return List.of(new Iron(), new Iron(), new Wood());
    }


    @Override
    public WeaponItem getCraftedItem() {
        return new IronSword();
    }
}
