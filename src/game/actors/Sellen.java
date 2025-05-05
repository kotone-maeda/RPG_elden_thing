package game.actors;

import game.behaviours.WanderBehaviour;

public class Sellen extends NPC{

    /**
     * Constructor for NPCs without stamina
     *
     * @param name        Name to call the NPC in the UI
     * @param displayChar Character to represent the NPC in the UI
     * @param hitPoints   NPC's starting number of hitpoints
     */
    public Sellen(String name, char displayChar, int hitPoints) {
        super(name, displayChar, 150);
        behaviours.put(999, new WanderBehaviour());
    }


}
