import java.util.Scanner;
public class Rabbit{
    Scanner helpy = new Scanner(System.in);

    public void actionPrompt(GameMap map, GameStats stats){
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Where will you go, dear friend?\n(F)orward\n(B)ackward\n(L)eft\n(R)ight\n(P)revious");
        System.out.println("======================================================================================");
        String input = helpy.nextLine();
        if (!(input.toUpperCase().equals("F") || input.toUpperCase().equals("FORWARD") || input.toUpperCase().equals("B") ||
            input.toUpperCase().equals("BACKWARD") || input.toUpperCase().equals("L") || input.toUpperCase().equals("LEFT") ||
            input.toUpperCase().equals("R") || input.toUpperCase().equals("RIGHT") || input.toUpperCase().equals("P") ||
            input.toUpperCase().equals("PREVIOUS")))
        {
            System.out.println("======================================================================================");
            System.out.println("I cannot understand your response, dear friend.");
            actionPrompt(map, stats);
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
            if (stats.steps == 0){
                System.out.println("======================================================================================");
                System.out.println("How can you return to a room you have never been to, rabbit?");
                actionPrompt(map, stats);
            }
            else if (map.previousRoom.size() == 0){
                System.out.println("======================================================================================");
                System.out.println("You tried to return to the last place you visted, but you are already in it.");
                actionPrompt(map, stats);
            }
            else{
                map.previous();
                stats.steps += 1;
                System.out.println("======================================================================================");
            }
        }
    }

    public String answerPrompt(){
        String answer = helpy.nextLine().toUpperCase();
        while (!(answer.toUpperCase().equals("Y") || answer.toUpperCase().equals("N"))){
            System.out.println("Care to try answering again, rabbit?");
            answer = helpy.nextLine();
        }
        return answer;
    }
}
