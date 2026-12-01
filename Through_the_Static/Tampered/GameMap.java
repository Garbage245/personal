import java.util.Stack;
public class GameMap{
    Room currentRoom;
    Stack<Room> previousRoom = new Stack<>();
    Room[] roomList = new Room[81];

    // maybe the static spawns based on which proxy is there? cuz if there's no proxy how will it
    // pick descriptions?
    public GameMap(GameStats stats, int mapType){
        if (mapType == 0){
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

                if (i == 40){
                    roomList[i].desc = getSpawnDesc(stats);
                }
                else if (i == 3 || i == 9 || i == 43 || i == 62 || i == 66 || i == 72){
                    // set all page rooms to have a page
                    roomList[i].assignPage();
                }
                else{
                    roomList[i].assignDesc();
                }
            }
        }
        else if (mapType == 1){
            if (stats.chosenProxy != null){
                // make static map if a proxy was made
                // if a proxy is made, change the corresponding forestMap and staticMap room desc
            }
        }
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
        // add proxy conditional
        // add ligther conditional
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

    public void removePageDesc(){
        currentRoom.desc = "there is no longer a page here.";
    }

    // remove item? instead of removePageDesc

    public String getSpawnDesc(GameStats stats){
        // return number of pages
        if (stats.steps != 0){
            String desc = "welcome back, rabbit. i see you have collected ";
            desc += stats.pagesCollected;
            desc += " pages. well done, my friend.";
            return desc;
        }
        else{
            return "welcome, rabbit. i assume you already know what to do, so i shall leave you to it.";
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
        String[] possibleStaticDesc = {};
        
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*10)];
        }

        public void assignPage(){
            desc = "page";
        }
    }
}
