import java.util.Map;
import java.util.HashMap;
public class GameStats{
    GameMap currentMap;
    Proxy chosenProxy;
    int pagesCollected;
    int burnedPages;
    int steps;
    int rng;
    Map<Integer, Items> inventory = new HashMap<>();

    public GameStats(){
        pagesCollected = 0;
        steps = 0;
        burnedPages = 0;
        rng = (int)(Math.random() * (48 - 1 + 1)) + 1;
        // determine whether a proxy is made
        // proxy chosen is based on rng 1-48. number = rabbit number
        if (rng == 1){
            // set room 1 to vessel
        }
        else if (rng == 22){
            chosenProxy = new Proxy("Zero", rng);
        }
        else if (rng == 33){
            chosenProxy = new Proxy("Vanity, Angel of Static", rng);
        }
        else if (rng == 36){
            chosenProxy = new Proxy("Ark", rng);
        }
        else if (rng == 45){
            chosenProxy = new Proxy("Gravedigger", rng);
        }
    }
}