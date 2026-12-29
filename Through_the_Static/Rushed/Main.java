public class Main{
    public static void main(String[] args) {
        Pages pages = new Pages();
        GameStats stats = new GameStats();
        GameMap map = new GameMap(stats);
        Rabbit rabbit = new Rabbit();
       while (stats.pagesCollected + stats.pagesBurned != 8){
        map.roomDesc(stats, pages, rabbit);
        rabbit.actionPrompt(map, stats);
       }
       for (int i = 1; i < 9; i++){
        System.out.println(stats.pageInventory.poll().getMessage());
       }
    }
}
