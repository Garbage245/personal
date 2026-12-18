import java.util.Scanner;
public class Rabbit{
    Scanner helpy = new Scanner(System.in);
    // code player actions and prompts

    // add proxy specific dialogue. ugh. maybe make an array of size 3 arrays. each size 3 array holds the prompt dialogue and
    // is picked based on currentMap.mapType
    // add this last.
    public void actionPrompt(GameMap map, GameStats stats){
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("where will you go?:\n (F)orward\n (B)ackward\n (L)eft\n (R)ight\n (P)revious");
        System.out.println("======================================================================================");
        String input = helpy.nextLine();
        if (!(input.toUpperCase().equals("F") || input.toUpperCase().equals("FORWARD") || input.toUpperCase().equals("B") ||
            input.toUpperCase().equals("BACKWARD") || input.toUpperCase().equals("L") || input.toUpperCase().equals("LEFT") ||
            input.toUpperCase().equals("R") || input.toUpperCase().equals("RIGHT") || input.toUpperCase().equals("P") ||
            input.toUpperCase().equals("PREVIOUS")))
        {
            System.out.println("======================================================================================");
            System.out.println("i cannot understand your response, dear friend.");
            actionPrompt(map, stats);
        }
        else if (input.toUpperCase().equals("F") || input.toUpperCase().equals("FORWARD")){
            map.forward(stats, this);
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if(input.toUpperCase().equals("B") || input.toUpperCase().equals("BACKWARD")){
            map.backward(stats, this);
            stats.steps += 1;
            System.out.println("======================================================================================");
        } 
        else if (input.toUpperCase().equals("L") || input.toUpperCase().equals("LEFT")){
            map.left(stats, this);
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if (input.toUpperCase().equals("R") || input.toUpperCase().equals("RIGHT")){
            map.right(stats, this);
            stats.steps += 1;
            System.out.println("======================================================================================");
        }
        else if (input.toUpperCase().equals("P") || input.toUpperCase().equals("PREVIOUS")){
            if (map.previousRoom.empty()){
                System.out.println("======================================================================================");
                System.out.println("how can you return to a room you have never been to, rabbit?");
                actionPrompt(map, stats);
            }
            else{
                map.previous();
                stats.steps += 1;
                System.out.println("======================================================================================");
            }
        }
    }

    
    // public void collectPrompt(GameMap map, GameStats stats){
    //     // "there is a " + map.getDesc() + " here. will you collect it Y/N"
    //     System.out.println("there is a " + map.getDesc() + " here. will you collect it? Y/N");
    //     String input = helpy.nextLine();
    //     while (!(input.toUpperCase().equals("Y") || input.toUpperCase().equals("N"))){
    //         System.out.println("care to try answering again, rabbit?");
    //         input = helpy.nextLine();
    //     }
    //     if (input.toUpperCase().equals("Y")){
    //         // change description
    //         // map.removePageDesc();
    //         map.removeItemDesc();
    //         // pages.getPage(stats);
    //         System.out.println("======================================================================================");
    //         // map.roomDesc(stats, pages, this);
    //     }
    //     else if (input.toUpperCase().equals("N")){
    //         // "there is still a " + map.getDesc() + " here, but you do not want it."
    //         System.out.println("there is still a " + map.getDesc() + " here, but you do not want it.");
    //         System.out.println("======================================================================================");
            
    //     }
    // }

    // generic "do thing? Y/N" prompter
    // for yes or no quesitons?
    public String answerPrompt(){
        String answer = helpy.nextLine().toUpperCase();
        while (!(answer.toUpperCase().equals("Y") || answer.toUpperCase().equals("N"))){
            System.out.println("care to try answering again, rabbit?");
            answer = helpy.nextLine();
        }
        return answer;
    }
}
