package game.effects.instants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.NPC;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * An instant effect that spawns an NPC in a random valid adjacent location.
 * 
 * @author Brian Wu
 */
public class SpawnNpcEffect implements InstantEffect {
    private final Random random = new Random();
    private final NPC npcToSpawn;

    /**
     * Constructor.
     * @param npcToSpawn the NPC to spawn
     */
    public SpawnNpcEffect(NPC npcToSpawn) {
        this.npcToSpawn = npcToSpawn;
    }

    /**
     * Spawn the NPC in a random valid adjacent location.
     * A valid location is one where the NPC can enter.
     * @param map the map where the effect is being applied
     * @param location the location where the effect is being applied
     * @param actor the actor that triggered the effect
     */
    @Override
    public void apply(GameMap map, Location location, Actor actor) {
        // Get all valid adjacent locations where we can spawn the NPC
        List<Location> validLocations = new ArrayList<>();
        for (Exit exit : location.getExits()) {
            Location adjacent = exit.getDestination();
            if (adjacent.canActorEnter(npcToSpawn)) {
                validLocations.add(adjacent);
            }
        }

        // If we have valid locations, spawn the NPC in a random one
        if (!validLocations.isEmpty()) {
            Location spawnLocation = validLocations.get(random.nextInt(validLocations.size()));
            spawnLocation.addActor(npcToSpawn);
        }
    }
} 