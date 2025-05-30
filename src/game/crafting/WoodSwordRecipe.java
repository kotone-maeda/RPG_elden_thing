package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.items.Wood;
import game.weapons.WeaponItem;
import game.weapons.WoodSword;

import java.util.List;

public class WoodSwordRecipe implements Craftable{
    @Override
    public List<Item> getRecipe() {
        return List.of(new Wood(), new Wood(), new Wood());
    }

    @Override
    public WeaponItem getCraftedItem(){
        return new WoodSword();
    }
}
