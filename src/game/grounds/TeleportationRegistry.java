package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.Status;

import java.util.ArrayList;
import java.util.List;

public class TeleportationRegistry {
    private static ArrayList<Location> targets = new ArrayList<>();

    public static void register(Location location){
        targets.add(location);
    }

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
