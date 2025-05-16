package game.behaviours.conditions;


import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class HPcondition implements Condition {
    private int number;
    private Compare compare;

    public HPcondition(int number, Compare compare) {
        this.number = number;
        this.compare = compare;
    }

    @Override
    public boolean isValid(Actor otherActor) {
        if (compare.equals(Compare.LESS_THAN)){
            return otherActor.getAttribute(BaseActorAttributes.HEALTH) < number;
        }
        return false;
    }
}
