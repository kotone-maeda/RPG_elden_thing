package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.displays.Display;
import game.Ability;
import game.Status;
import game.actions.AttackAction;
import game.actions.ConsumeAction;
import game.behaviours.conditions.SurroundingHatchCondition;
import game.items.Egg;

import java.util.Random;
import java.util.List;

public class GoldenBeetle extends NPC {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';
    private static final int EGG_PRODUCTION_INTERVAL = 5;

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
        this.addCapability(Ability.ATTACKABLE);
        this.addCapability(Ability.FOLLOWABLE);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Location currentLocation = map.locationOf(this);

//        Egg egg = new Egg("Golden Egg", new GoldenBeetle(), new SurroundingHatchCondition(Status.CURSED), 0, 20); // 0 health increase, 20 stamina

        return new DoNothingAction();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        actions.add(new ConsumeAction(this, 15, 1000)); // Heal 15 HP and grant 1000 runes

        return actions;
    }
}
