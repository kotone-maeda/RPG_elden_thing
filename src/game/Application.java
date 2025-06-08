package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.actors.*;
import game.actors.bedofchaos.BedOfChaos;
import game.behaviours.strategies.RandomBehaviourStrategy;
import game.crafting.IronSwordRecipe;
import game.crafting.StoneSwordRecipe;
import game.crafting.WoodSwordRecipe;
import game.grounds.*;
import game.items.*;

import java.util.Arrays;
import java.util.List;

/**
 * The main class to setup and run the game.
 * @author Adrian Kristanto
 */
public class Application {

    /**
     * The main method that initializes and runs the game.
     * Creates the game world, sets up the map with various ground types,
     * and initializes the game environment.
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil());

        List<String> map = Arrays.asList(
                "xxxx...xxxxxxxxxxxxxxxxxxxxxxx........xx",
                "xxx.....xxxxxxx..xxxxxxxxxxxxx.........x",
                "..........xxxx....xxxxxxxxxxxxxx.......x",
                "....xxx...........xxxxxxxxxxxxxxx.....xx",
                "...xxxxx...........xxxxxxxxxxxxxx.....xx",
                "...xxxxxxxxxx.......xxxxxxxx...xx......x",
                "....xxxxxxxxxx........xxxxxx...xxx......",
                "....xxxxxxxxxxx.........xxx....xxxx.....",
                "....xxxxxxxxxxx................xxxx.....",
                "...xxxx...xxxxxx.....#####.....xxx......",
                "...xxx....xxxxxxx....#___#.....xx.......",
                "..xxxx...xxxxxxxxx...#___#....xx........",
                "xxxxx...xxxxxxxxxx...##_##...xxx.......x",
                "xxxxx..xxxxxxxxxxx.........xxxxx......xx",
                "xxxxx..xxxxxxxxxxxx.......xxxxxx......xx");

        GameMap gameMap = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(gameMap);

        List<String> limveldMap = Arrays.asList(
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
                "....xxxx...xxxxxx");

        GameMap limveldGameMap = new GameMap("Limveld", groundFactory, limveldMap);
        world.addGameMap(limveldGameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        Player player = new Player("Farmer", '@', 100, 200);
        world.addPlayer(player, gameMap.at(23, 10));
        player.addItemToInventory(new InheritreeSeed());
        player.addItemToInventory(new BloodroseSeed());
        player.addBalance(2000);


        // for crafting testing purposes
        player.addItemToInventory(new Stone());
        player.addItemToInventory(new Stone());
        player.addItemToInventory(new Iron());
        player.addItemToInventory(new Iron());
        player.addItemToInventory(new Wood());
        player.addItemToInventory(new Wood());
        gameMap.at(24,10).setGround(new CraftingTable(List.of(
                new IronSwordRecipe(),
                new StoneSwordRecipe(),
                new WoodSwordRecipe()
        )));

        SpiritGoat spiritGoat = new SpiritGoat();
        gameMap.at(20, 13).addActor(spiritGoat);

        OmenSheep omenSheep = new OmenSheep();
        gameMap.at(26, 13).addActor(omenSheep);

        gameMap.at(34, 14).addActor(new GoldenBeetle());

        gameMap.at(25, 13).addActor(new Sellen());

        gameMap.at(17, 13).addActor(new MerchantKale());

        gameMap.at(22, 13).addActor(new Guts());

        limveldGameMap.at(4, 4).addActor(new OmenSheep(new RandomBehaviourStrategy()));

        // Teleportation
        Location teleportL1 = gameMap.at(23, 14);
        teleportL1.setGround(new TeleportationCircle());
        TeleportationRegistry.register(teleportL1);

        Location teleportL2 = gameMap.at(1, 1);
        teleportL2.setGround(new TeleportationCircle());
        TeleportationRegistry.register(teleportL2);

        Location teleportLimveldL1 = limveldGameMap.at(1, 1);
        teleportLimveldL1.setGround(new TeleportationCircle());
        TeleportationRegistry.register(teleportLimveldL1);

        // game setup
        gameMap.at(24, 11).addItem(new Talisman());

        // Add Dwayne to the map
        gameMap.at(30, 10).setGround(new Dwayne());

        // Add Behelit and RottenStatue
        gameMap.at(27, 11).addItem(new Behelit());
        gameMap.at(26, 11).addItem(new RottenStatue());

        BedOfChaos boss = new BedOfChaos("BedOfChaos");
        limveldGameMap.at(5, 6).addActor(boss);

        world.run();

        // Display You Died message
        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}
