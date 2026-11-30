import java.util.Map;
import java.util.HashMap;

/**
 * Stores the player's game statistics, including collected pages,
 * movement count, and page inventory.
 */
public class GameStats{
    int pagesCollected;
    int steps;
    Map<Integer, Page> inventory = new HashMap<>();

    /**
     * Initializes the player's statistics with zero pages collected
     * and zero steps taken.
     */
    public GameStats(){
        pagesCollected = 0;
        steps = 0;
    }
}