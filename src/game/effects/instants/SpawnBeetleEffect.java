package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.GoldenBeetle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SpawnBeetleEffect implements InstantEffect {
    private final Random random = new Random();

    public SpawnBeetleEffect() {};

    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get all valid adjacent locations where we can spawn the beetle
        List<Location> validLocations = new ArrayList<>();
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.canActorEnter(new GoldenBeetle())) {
                validLocations.add(adjacent);
            }
        }

        // If we have valid locations, spawn the beetle in a random one
        if (!validLocations.isEmpty()) {
            Location spawnLocation = validLocations.get(random.nextInt(validLocations.size()));
            spawnLocation.addActor(new GoldenBeetle());
        }
    };
}
