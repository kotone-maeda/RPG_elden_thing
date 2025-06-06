// src/game/actors/bedofchaos/GrowBehaviour.java
package game.actors.bedofchaos;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * 只负责让 BedOfChaos 每回合“生长一次”并回血，然后返回 DoNothingAction。
 */
public class GrowBehaviour implements BossBehaviour {

    @Override
    public Action getAction(BedOfChaos boss, GameMap map, Display display) {
        // 交给 boss.performGrow(...) 真实完成“生长+回血+日志打印”。
        return boss.performGrow(display);
    }
}
