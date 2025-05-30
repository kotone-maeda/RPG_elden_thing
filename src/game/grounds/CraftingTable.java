package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CraftAction;
import game.crafting.Craftable;
import game.crafting.IronSwordRecipe;
import game.crafting.StoneSwordRecipe;
import game.crafting.WoodSwordRecipe;

import java.util.ArrayList;
import java.util.List;

public class CraftingTable extends Ground {
    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name
     */
    public CraftingTable(char displayChar, String name) {
        super('%', "Crafting Table");
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList list = new ActionList();

        List<Craftable> allCraftables = List.of(
                new IronSwordRecipe(),
                new StoneSwordRecipe(),
                new WoodSwordRecipe()
        );

        for (Craftable craftable : allCraftables) {
            List<Item> materials = new ArrayList<>(craftable.getRecipe());

            for (Item itemsNeeded : materials) {
                for (Item inventoryItem : actor.getItemInventory()) {
                    //materials.removeIf(material -> material == inventoryItem);  OP WAY OF DOING THIS
                    if (itemsNeeded.getClass() == inventoryItem.getClass()) {
                        materials.remove(itemsNeeded);
                    }
                }
            }

            if (materials.isEmpty()) {
                list.add(new CraftAction(craftable));
            }
        }

        return list;
    }
}
