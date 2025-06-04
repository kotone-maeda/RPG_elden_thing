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

/**
 * A special type of ground that allows actors to craft weapons using available recipes.
 *
 * The CraftingTable enables players to convert materials in their inventory into
 * crafted weapons such as IronSword, StoneSword, or WoodSword, provided they meet
 * the required recipe defined by Craftable implementations.
 *
 * Each instance of the crafting table is represented by the '%' character on the map.
 */
public class CraftingTable extends Ground {

    /**
     * Constructs a CraftingTable ground tile with a display character '%' and the name "Crafting Table".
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
