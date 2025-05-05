package game.actors.npcs.creatures;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Status;
import game.actions.WanderBehaviour;
import game.actors.npcs.*;

/**
 * Class representing Spirit Goat.
 *
 * @author Maeda Kotone
 */
public class SpiritGoat extends NPC {
    private final static int TURNS = 10;

    /**
     * Constructor.
     */
    public SpiritGoat(){
        super("Spirit Goat", 'y', 50);

        this.addCapability(Status.EPHEMERAL);
        this.addAttribute(NPCAttributes.TURNS, new BaseActorAttribute(TURNS));

        this.addCapability(Status.WANDERABLE);
        this.addBehaviour(new WanderBehaviour());
    }

    @Override
    public void cure(Actor actor, Location currentLocation)
    {
        this.modifyAttribute(NPCAttributes.TURNS, ActorAttributeOperations.UPDATE, TURNS);
    }
}
