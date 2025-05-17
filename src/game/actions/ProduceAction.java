package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.OmenSheep;
import game.actors.SpiritGoat;
import game.behaviours.conditions.TurnsHatchCondition;
import game.items.Egg;

import java.util.ArrayList;
import java.util.Random;

/**
 * <p>
 * method on the wrapped producer.  If the producer returns a non-null
 * {@link GameEntity}, this action reports that the actor produced that entity;
 * otherwise it reports that production failed.
 * </p>
 *
 * @see GameEntity
 * @author Jun Li
 */
public class ProduceAction extends Action {
    private final Random random = new Random();
    private boolean produceEgg;
    private Egg egg;
    private Actor baby;

    /**
     * Constructs a ProduceAction for the given producer.
     */
    public ProduceAction(Egg egg) {
        this.egg = egg;
        produceEgg = true;
    }

    public ProduceAction(Actor baby){
        this.baby = baby;
        produceEgg = false;
    }

    /**
     * Invokes the producer to create a new entity on the map.
     *
     * @param actor the {@link Actor} performing this action
     * @param map   the {@link GameMap} in which production takes place
     * @return a string describing the result of the production
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        boolean canProduce = true;
        if(produceEgg){
            canProduce = produceEgg(actor, map);
            if(canProduce)
                return actor + " produced " + egg + ".";
        }else{
            canProduce = produceBaby(actor, map);
            if(canProduce)
                return actor + " produced " + baby + ".";
        }
        return actor + " could not produce.";
    }

    /**
     * A menu description shown when the player is choosing an action.
     *
     * @param actor the {@link Actor} to whom the menu is shown
     * @return a brief description of this action for display in menus
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces its offspring.";
    }

    private boolean produceEgg(Actor actor, GameMap map){
        map.locationOf(actor).addItem(egg);
        return true;
    }

    private boolean produceBaby(Actor actor, GameMap map){
        Location myLocation = map.locationOf(actor);
        ArrayList<Location> babyLocations = new ArrayList<>();

        for (Exit exit: myLocation.getExits())
        {
            if(exit.getDestination().canActorEnter(actor))
            {
                babyLocations.add(exit.getDestination());
            }
        }

        if(babyLocations.isEmpty()){
            return false;
        }
        Location babyLocation = babyLocations.get(random.nextInt(babyLocations.size()));
        babyLocation.addActor(baby);
        return true;
    }
}
