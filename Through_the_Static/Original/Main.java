/**
 * Starts and manages the main game loop.
 * The game continues until the player collects all eight pages.
 */
public class Main{
    /**
     * Creates the game objects, runs the game loop, and displays
     * the messages stored in the collected pages after the game ends.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Pages pages = new Pages();
        GameStats stats = new GameStats();
        GameMap map = new GameMap(stats);
        Rabbit rabbit = new Rabbit();
       while (stats.pagesCollected != 8){
        map.roomDesc(stats, pages, rabbit);
        rabbit.actionPrompt(map, stats);
       }
       for (int i = 1; i < 9; i++){
        System.out.println(stats.inventory.get(i).getMessage());
       }
    }
}
