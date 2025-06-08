package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.GoldenBeetle;
import game.actors.Player;
import game.actors.bedofchaos.BedOfChaos;
import game.behaviours.strategies.RandomBehaviourStrategy;
import game.grounds.Floor;
import game.grounds.Wall;
import game.grounds.Soil;
import game.grounds.Blight;
import game.grounds.CraftingTable;
import game.grounds.TeleportationCircle;

import java.util.Arrays;
import java.util.List;


public class Application {

    public static void main(String[] args) {

        Display display = new Display();
        World world = new World(display);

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

        BedOfChaos boss = new BedOfChaos("BedOfChaos");
        limveld.at(4, 4).addActor(boss);

        Player player = new Player("Tester", '@', 100, 200);
        world.addPlayer(player, limveld.at(6, 4));

        world.run();
    }
}
