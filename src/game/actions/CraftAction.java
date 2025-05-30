package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.crafting.Craftable;

public class CraftAction extends Action {

    private Craftable craftable;

    public CraftAction(Craftable craftable) {
        this.craftable = craftable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        for (Item item : craftable.getRecipe()){
            actor.removeItemFromInventory(item);
        }
        actor.addItemToInventory(craftable.getCraftedItem());
        return craftable.getCraftedItem() + " has been crafted and added to the inventory.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + "crafts" + craftable.getCraftedItem();
    }
}
