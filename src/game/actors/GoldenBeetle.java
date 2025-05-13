package game.actors;

public class GoldenBeetle extends NPC {
    private static final int HIT_POINTS = 25;
    private static final char DISPLAY_CHAR = 'b';

    public GoldenBeetle() {
        super("Golden Beetle", DISPLAY_CHAR, HIT_POINTS);
    }
}
