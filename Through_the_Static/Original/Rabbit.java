import java.util.Scanner;

/**
 * Handles player input and interaction during the game.
 * The player uses this class to move between rooms and choose whether
 * to collect pages.
 */
public class Rabbit{
    Scanner helpy = new Scanner(System.in);

    /**
     * Prompts the player to choose a direction and processes the movement.
     * Accepts both single-letter and full-word movement commands.
     *
     * @param map the game map used to move the player
     * @param stats the game statistics updated when the player moves
     */
    public void actionPrompt(GameMap map, GameStats stats){
        System.out.println("where will you go:\n (F)orward\n (B)ackward\n (L)eft\n (R)ight\n (P)revious");
        System.out.println("======================================================================================");
        String input = helpy.nextLine();
        if (!(input.toUpperCase().equals("F") || input.toUpperCase().equals("FORWARD") || input.toUpperCase().equals("B") ||
            input.toUpperCase().equals("BACKWARD") || input.toUpperCase().equals("L") || input.toUpperCase().equals("LEFT") ||
            input.toUpperCase().equals("R") || input.toUpperCase().equals("RIGHT") || input.toUpperCase().equals("P") ||
            input.toUpperCase().equals("PREVIOUS")))
        {
            System.out.println("i cannot understand your response, dear friend.");
            System.out.println("======================================================================================");
        }
        else if (input.toUpperCase().equals("F") || input.toUpperCase().equals("FORWARD")){
            map.forward();
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if(input.toUpperCase().equals("B") || input.toUpperCase().equals("BACKWARD")){
            map.backward();
            stats.steps += 1;
            System.out.println("======================================================================================");
        } 
        else if (input.toUpperCase().equals("L") || input.toUpperCase().equals("LEFT")){
            map.left();
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if (input.toUpperCase().equals("R") || input.toUpperCase().equals("RIGHT")){
            map.right();
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if (input.toUpperCase().equals("P") || input.toUpperCase().equals("PREVIOUS")){
            map.previous();
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
    }

    /**
     * Asks the player whether they want to collect a page in the current room.
     * If the player accepts, the page is added to the inventory. If the player
     * declines, the page remains in the room.
     *
     * @param map the game map containing the current room
     * @param stats the game statistics and player inventory
     * @param pages the page collection used to retrieve the next page
     */
    public void collectPrompt(GameMap map, GameStats stats, Pages pages){
        System.out.println("there is a page here. will you collect it? Y/N");
        String input = helpy.nextLine();
        if (!(input.toUpperCase().equals("Y") || input.toUpperCase().equals("N"))){
            //
        }
        if (input.toUpperCase().equals("Y")){
            // change description
            map.removePageDesc();
            pages.getPage(stats);
            System.out.println("======================================================================================");
            actionPrompt(map, stats);
        }
        else if (input.toUpperCase().equals("N")){
            System.out.println("there is still a page here, but you do not want it.");
            System.out.println("======================================================================================");
            actionPrompt(map, stats);
            
        }
    }
}
