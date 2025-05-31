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
import java.util.ListIterator;

public class CraftingTable extends Ground {
    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name
     */
    public CraftingTable() {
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
            ListIterator<Item> materialsIter = materials.listIterator();

            List<Item> inventory = new ArrayList<>(actor.getItemInventory());
            ListIterator<Item> inventoryIter = inventory.listIterator();

            while (materialsIter.hasNext()) {
                Item materialItem = materialsIter.next();
                while (inventoryIter.hasNext()) {
                    Item inventoryItem = inventoryIter.next();
                    if (materialItem.getClass().equals(inventoryItem.getClass())){
                        materialsIter.remove();
                        inventoryIter.remove();
                        break;
                    }
                }
            }
            if (materials.isEmpty()){
                list.add(new CraftAction(craftable));
            }
        }

        return list;
    }
}
