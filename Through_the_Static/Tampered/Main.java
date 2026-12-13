public class Main{
    public static void main(String[] args) {
        Pages pages = new Pages();
        GameStats stats = new GameStats();
        GameMap forestMap = new GameMap(stats, 0);
        GameMap staticMap = new GameMap(stats, 1);
        Rabbit rabbit = new Rabbit();
        stats.currentMap = forestMap;
       while (stats.pagesCollected != 8 || stats.burnedPages != 8){
        // make a current map variable in GameStats
        // currentMap is used for the main loop
        stats.currentMap.roomDesc(stats, pages, rabbit);
        rabbit.actionPrompt(stats.currentMap, stats);
       }
       for (int i = 1; i < 9; i++){
        System.out.println(stats.inventory.get(i).getData());
       }
    }
}
