import java.util.LinkedList;
import java.util.Queue;
public class GameStats{
    GameMap currentMap;
    GameMap forestMap;
    GameMap staticMap;
    Proxy chosenProxy;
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
        hasLighter = true;
        rng = (int)(Math.random() * (48 - 1 + 1)) + 1;
        // determine whether a proxy is made
        // proxy chosen is based on rng 1-48. number = rabbit number
        if (rng == 22){
            chosenProxy = new Proxy("Zero", 77);
        }
        else if (rng == 33){
            chosenProxy = new Proxy("Vanity, Angel of Static", 33);
        }
        else if (rng == 36){
            chosenProxy = new Proxy("Ark", 22);
        }
        else if (rng == 45){
            chosenProxy = new Proxy("Gravedigger", 54);
        }
    }
}