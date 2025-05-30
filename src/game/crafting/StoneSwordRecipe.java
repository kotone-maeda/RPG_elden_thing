package game.crafting;

import edu.monash.fit2099.engine.items.Item;
import game.items.Stone;
import game.items.Wood;

import java.util.List;

public class StoneSwordRecipe implements Craftable{

    @Override
    public List<Item> getRecipe() {
        return List.of(new Stone(), new Stone(), new Wood());
    }
}
