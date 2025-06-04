package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.items.Stone;
import game.items.Wood;
import game.weapons.StoneSword;
import game.weapons.WeaponItem;

import java.util.List;

/**
 * Represents the crafting recipe for a StoneSword.
 *
 * This class implements the Craftable interface and defines a fixed recipe
 * consisting of two Stone and one Wood to produce a StoneSword.
 *
 * @author Adrian Budiyuwono
 */

public class StoneSwordRecipe implements Craftable{

    @Override
    public List<Item> getRecipe() {
        return List.of(new Stone(), new Stone(), new Wood());
    }

    @Override
    public WeaponItem getCraftedItem(){
        return new StoneSword();
    }
}
