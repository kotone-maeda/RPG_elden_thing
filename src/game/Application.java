// src/game/Application.java

package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.actors.bedofchaos.BedOfChaos;
import game.grounds.Floor;
import game.grounds.Wall;
import game.grounds.Soil;
import game.grounds.Blight;
import game.grounds.CraftingTable;
import game.grounds.TeleportationCircle;

import java.util.Arrays;
import java.util.List;

/**
 * 一个最简化的 Application，用于单独测试 BedOfChaos。
 * - 只创建 Limveld 地图（13×14），不创建 Valley 地图。
 * - 只放 BedOfChaos 和一个玩家。
 * - 玩家可以直接移动/等待，观察 BedOfChaos 的生长/回血/攻击行为。
 */
public class Application {

    public static void main(String[] args) {

        Display display = new Display();
        World world = new World(display);

        // ===== 构造一个专门用于测试 BedOfChaos 的 Limveld 地图 =====
        FancyGroundFactory groundFactory = new FancyGroundFactory(
                new Floor(), new Wall(), new Soil(), new Blight(), new CraftingTable(), new TeleportationCircle());

        List<String> limveldMapStrings = Arrays.asList(
                ".............xxxx",
                "..............xxx",
                "................x",
                ".................",
                "................x",
                "...............xx",
                "..............xxx",
                "..............xxx",
                "..............xxx",
                ".............xxxx",
                ".............xxxx",
                "....xxx.....xxxxx",
                "....xxxx...xxxxxx"
        );

        GameMap limveld = new GameMap("Limveld", groundFactory, limveldMapStrings);
        world.addGameMap(limveld);

        // ===== 在 Limveld 地图 (4,4) 放置 BedOfChaos =====
        BedOfChaos boss = new BedOfChaos("BedOfChaos");
        limveld.at(4, 4).addActor(boss);

        // ===== 在 Limveld 地图 (6,4) 放置玩家，距离 Boss 的曼哈顿距离 = 2 =====
        // 这样玩家一开始就处于“攻击范围外” (|6-4| + |4-4| = 2)，但再次移动就能触发攻击测试
        Player player = new Player("Tester", '@', 100, 200);
        world.addPlayer(player, limveld.at(6, 4));

        // ===== 启动游戏循环 =====
        world.run();
    }
}
