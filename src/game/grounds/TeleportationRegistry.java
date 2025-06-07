package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.Status;

import java.util.ArrayList;
import java.util.List;

/**
 * A registry for managing teleportation destination locations.
 *
 * @author Maeda Kotone
 */
public class TeleportationRegistry {
    private static ArrayList<Location> targets = new ArrayList<>();

    /**
     * Registers a location as a teleportation target.
     *
     * @param location the location to register as a possible destination
     */
    public static void register(Location location){
        targets.add(location);
    }

    /**
     * Returns a list of valid teleportation destinations from the given location.
     *
     * @param currentLocation the location to exclude from possible destinations
     * @return a list of eligible teleportation target locations
     */
    public static List<Location> getDestinations(Location currentLocation){
        List<Location> results = new ArrayList<>();
        for (int i=0; i< targets.size(); i++){
            if(!targets.get(i).equals(currentLocation)){
                if(targets.get(i).getGround().hasCapability(Status.ACCEPT_TELEPORTS)){
                    results.add(targets.get(i));
                }
            }
        }
        return results;
    }
}
