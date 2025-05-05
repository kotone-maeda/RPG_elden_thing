package game.actors.npcs.creatures;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Status;
import game.actors.npcs.*;
import game.actions.WanderBehaviour;
import game.items.plants.Inheritree;

/**
 * Class representing Omen Sheep.
 *
 * @author Maeda Kotone
 */
public class OmenSheep extends NPC {
    private final static int TURNS = 15;

    /**
     * Constructor.
     */
    public OmenSheep(){
        super("Omen Sheep", 'm', 75);

        this.addCapability(Status.EPHEMERAL);
        this.addAttribute(NPCAttributes.TURNS, new BaseActorAttribute(TURNS));

        this.addCapability(Status.WANDERABLE);
        this.addBehaviour(new WanderBehaviour());
    }

    @Override
    public void cure(Actor actor, Location currentLocation)
    {
        for (Exit exit: currentLocation.getExits())
        {
            Location destination = exit.getDestination();
            destination.addItem(new Inheritree());
        }
    }
}
