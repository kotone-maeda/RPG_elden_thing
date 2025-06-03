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
 * 一个最简化的 Application，用于单独测试 BedOfChaos：
 *  - 只创建 Limveld 地图，不创建 Valley 地图。
 *  - 只放 BedOfChaos 和一个玩家，方便观察它的生长/回血/攻击行为。
 */
public class Application {

    public static void main(String[] args) {

        Display display = new Display();
        World world = new World(display);

        // ===== 构造用于测试 BedOfChaos 的 Limveld 地图 =====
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
        // 这样玩家一开始就处于“攻击范围外”（|6-4| + |4-4| = 2），但下一步可以移动触发攻击
        Player player = new Player("Tester", '@', 100, 200);
        world.addPlayer(player, limveld.at(6, 4));

        // ===== 启动游戏循环，输入移动或等待命令来测试 BedOfChaos =====
        world.run();
    }
}
