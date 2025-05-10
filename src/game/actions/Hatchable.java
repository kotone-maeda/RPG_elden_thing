package game.actions;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents an item that can hatch into an {@link edu.monash.fit2099.engine.actors.Actor}
 * under certain conditions (for example, after spending a number of turns on the ground,
 * or when placed near certain entities).
 * <p>
 * Implementing classes must track whatever state is necessary (such as a turn counter
 * or proximity checks) and, when the conditions are met, remove themselves from the
 * given {@link Location} and spawn their new {@code Actor}.
 * </p>
 *
 * @author Jun Li
 */
public interface Hatchable {

    /**
     * Called once per turn (or upon relevant events) when this item remains at
     * the specified location.  If the item’s internal conditions are satisfied,
     * it should remove itself from the location and spawn its new {@code Actor}.
     *
     * @param location the {@link Location} containing this hatchable item
     */
    void hatchIfReady(Location location);
}
