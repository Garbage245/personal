import java.util.Map;
import java.util.HashMap;
public class GameStats{
    GameMap currentMap;
    Proxy chosenProxy;
    int pagesCollected;
    int steps;
    Map<Integer, Items> inventory = new HashMap<>();

    public GameStats(){
        pagesCollected = 0;
        steps = 0;
        // determine whether a proxy is made
        // proxy chosen is based on rng
    }
}