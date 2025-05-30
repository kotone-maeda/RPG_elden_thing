package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.weapons.WeaponItem;

import java.util.List;

public interface Craftable {
    List<Item> getRecipe();

    WeaponItem getCraftedItem();
}
