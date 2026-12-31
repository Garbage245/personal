import java.util.LinkedList;
import java.util.Queue;
public class GameStats{
    GameMap currentMap;
    int pagesCollected;
    int pagesBurned;
    boolean hasLighter;
    int steps;
    int rng;
    Queue<Page> pageInventory = new LinkedList<>();

    public GameStats(){
        pagesCollected = 0;
        steps = 0;
        pagesBurned = 0;
        hasLighter = false;
        rng = (int)(Math.random() * (48 - 1 + 1)) + 1;
    }
}