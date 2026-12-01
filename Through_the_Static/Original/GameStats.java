import java.util.Map;
import java.util.HashMap;
public class GameStats{
    int pagesCollected;
    int steps;
    Map<Integer, Page> inventory = new HashMap<>();

    public GameStats(){
        pagesCollected = 0;
        steps = 0;
    }
}