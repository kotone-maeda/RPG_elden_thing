package game.behaviours.conditions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * A condition that checks an actor's health points against a specified value.
 * This condition can be used to determine if an actor's HP meets certain criteria.
 * 
 * @author Adrian B.
 */
public class HPcondition implements Condition {
    /** The threshold value to compare the actor's HP against */
    private int number;
    /** The comparison operator to use */
    private Compare compare;

    /**
     * Constructor for HPcondition.
     * 
     * @param number the threshold value to compare against
     * @param compare the comparison operator to use
     */
    public HPcondition(int number, Compare compare) {
        this.number = number;
        this.compare = compare;
    }

    /**
     * Checks if the actor's health points meet the specified condition.
     * Currently supports checking if HP is more than the threshold value.
     * 
     * @param otherActor the actor whose HP is being checked
     * @return true if the actor's HP meets the condition, false otherwise
     */
    @Override
    public boolean isValid(Actor otherActor) {
        if (compare.equals(Compare.MORE_THAN)){
            return otherActor.getAttribute(BaseActorAttributes.HEALTH) > number;
        }
        return false;
    }
}
