public class Main{
    public static void main(String[] args) {
        Pages pages = new Pages();
        GameStats stats = new GameStats();
        stats.forestMap = new GameMap(stats, 0);
        stats.staticMap = new GameMap(stats, 1);
        Rabbit rabbit = new Rabbit();
        stats.currentMap = stats.forestMap;
       while (stats.pagesCollected + stats.pagesBurned != 8){
        // make a current map variable in GameStats
        // currentMap is used for the main loop
        stats.currentMap.roomDesc(stats, pages, rabbit);
        rabbit.actionPrompt(stats.currentMap, stats);
       }
       for (int i = 1; i < 9; i++){
        System.out.println(stats.pageInventory.poll().getData());
       }
    }
}
