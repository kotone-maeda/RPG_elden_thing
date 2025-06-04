package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.crafting.Craftable;

import java.util.ArrayList;
import java.util.List;

/**
 * An action that allows an actor to craft an item using a specified recipe.
 * The recipe is defined by a Craftable object, which contains the list of required items
 * and the resulting crafted item.
 */
public class CraftAction extends Action {

    /**
     * The craftable item containing recipe and result information.
     */
    private Craftable craftable;

    /**
     * Constructor for CraftAction.
     *
     * @param craftable the craftable object representing the item to be crafted
     */
    public CraftAction(Craftable craftable) {
        this.craftable = craftable;
    }

    /**
     * Executes the craft action.
     * Removes each required item from the actor's inventory and adds the crafted item.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of the action's outcome.
     */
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

    /**
     * Returns a string describing the action in the menu.
     *
     * @param actor The actor performing the action.
     * @return a menu description string.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " crafts " + craftable.getCraftedItem();
    }
}
