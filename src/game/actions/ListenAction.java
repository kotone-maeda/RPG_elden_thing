package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Listenable;
import game.actors.Player;

public class ListenAction extends Action {
    private Listenable target;

    public ListenAction(Listenable target) {
        this.target = target;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return target.sayMonologue(actor, map.locationOf(actor));
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + target;
    }
}
