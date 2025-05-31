package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.crafting.Craftable;

import java.util.ArrayList;
import java.util.List;

public class CraftAction extends Action {

    private Craftable craftable;

    public CraftAction(Craftable craftable) {
        this.craftable = craftable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        List<Item> recipe = new ArrayList<>(craftable.getRecipe());

        for (Item recipeItem : recipe){
            for (Item invItem : actor.getItemInventory()){
                if (recipeItem.getClass().equals(invItem.getClass())){
                    actor.removeItemFromInventory(invItem);
                    break;
                }
            }
        }

        actor.addItemToInventory(craftable.getCraftedItem());
        return craftable.getCraftedItem() + " has been crafted and added to the inventory.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " crafts " + craftable.getCraftedItem();
    }
}
