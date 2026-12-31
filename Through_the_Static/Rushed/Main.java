public class Main{
    public static void main(String[] args) {
        Pages pages = new Pages();
        GameStats stats = new GameStats();
        GameMap map = new GameMap(stats);
        Rabbit rabbit = new Rabbit();
        System.out.print("\033[2J");
        while (stats.pagesCollected + stats.pagesBurned != 8){
            map.roomDesc(stats, pages, rabbit);
            if (stats.pagesCollected + stats.pagesBurned != 8){
                rabbit.actionPrompt(map, stats);
            }
        }
        System.out.println("And that's all 8 pages.\nYou did it, dear friend.\nPlease, read this message to the end.");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        for (int i = 1; i < 9; i++){
                System.out.println(stats.pageInventory.poll().getMessage());
        }
        if (stats.pagesBurned == 8){
            System.out.println("======================================================================================");
            System.out.println("There is still more on the back.");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("no co[s]t\ntoo gr[e]at.\nno mind\nto think.\nno wi[l]l\nt[o] b[r][e]ak.\nno voice\nto cr[y] s[u][f][f][e][r]ing.");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        }
    }
}
