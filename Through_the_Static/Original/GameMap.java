import java.util.Stack;
import java.util.ArrayList;
public class GameMap{
    Room currentRoom;
    Stack<Room> previousRoom = new Stack<>();
    Room[] roomList = new Room[81];

    public GameMap(GameStats stats){
        for (int i = 0; i < 81 ; i++){
            roomList[i] = new Room();
        }
        for (int i = 0; i < 81 ; i++){
            if (i - 9 >= 0){
            roomList[i].forward = roomList[i-9];
            }
            if (i + 9 < 81){
                roomList[i].backward = roomList[i+9];
            }
            if (!(i % 9 == 0)){
                roomList[i].left = roomList[i-1];
            }
            if (!(i % 9 == 8)){
                roomList[i].right = roomList[i+1];
            }
            if (i != 40){
                roomList[i].assignDesc();
            }
            else{
                roomList[i].desc = getSpawnDesc(stats);
            }
        }
        this.currentRoom = roomList[40];
        assignPage();
    }

    public void forward(){
        if (currentRoom.forward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.forward;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    public void backward(){
        if (currentRoom.backward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.backward;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    public void left(){
        if (currentRoom.left != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.left;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    public void right(){
        if (currentRoom.right != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.right;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    public void previous(){
        currentRoom = previousRoom.pop();
    }

    public void roomDesc(GameStats stats, Pages pages, Rabbit rabbit){
        if (currentRoom.desc.equals("page")){
            rabbit.collectPrompt(this, stats, pages);
        }
        else if (currentRoom.equals(roomList[40])){
            currentRoom.desc = getSpawnDesc(stats);
            System.out.println(currentRoom.desc);

        }
        else{
            System.out.println(currentRoom.desc);
        }
    }

    public void assignPage(){
        ArrayList<Integer> array = new ArrayList<>();
        while (array.size() != 8){
            int randomNum = (int)((Math.random()*80));
            if (randomNum != 40){
                if (!array.contains(randomNum)){
                    array.add(randomNum);
                }
            }
        }
        for (int roomNumber : array){
            roomList[roomNumber].desc = "page";
        }
    }

    public void removePageDesc(){
        currentRoom.desc = "there is no longer a page here.";
    }

    public String getSpawnDesc(GameStats stats){
        // return number of pages
        if (stats.steps != 0){
            String desc = "welcome back, rabbit. i see you have collected ";
            desc += stats.pagesCollected;
            desc += " pages. well done, my friend.";
            return desc;
        }
        else{
            return "======================================================================================\n" +
                    "welcome, rabbit. i assume you already know what to do, so i shall leave you to it.";
        }
    }

    private class Room{
        Room forward = null;
        Room backward = null;
        Room left = null;
        Room right = null;
        String desc = null;
        String[] possibleDesc = {
                                "there are trees for as far as you can see.",
                                "all you can see are trees. or so that is what you think.", 
                                "are the things i tell you truly here in front of you?",
                                "you saw a figure. it is only a tree.",
                                "you thought you saw something stare at you in the distance, but only for a moment.",
                                "is this what you want to do, rabbit?",
                                "do you know who you are?",
                                "if i told you this was not a forest, would you believe me?",
                                "the forest stretches on and on. is this even a forest?",
                                "you cannot see the end of the forest. how does this make you feel?"
        };
        
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*10)];
        }
    }
}
