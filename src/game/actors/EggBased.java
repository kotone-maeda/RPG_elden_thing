package game.actors;

import edu.monash.fit2099.engine.positions.Location;

public interface EggBased {
    boolean canHatch(Location currentLocation, int turnsOnGround);
    boolean hatch(Location currentLocation);
}
