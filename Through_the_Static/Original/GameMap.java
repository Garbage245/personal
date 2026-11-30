import java.util.Stack;
import java.util.ArrayList;

/**
 * Represents the game's map and manages the player's movement between rooms.
 * The map contains 81 rooms arranged in a 9-by-9 grid, with the player
 * starting in the center room. Eight rooms are randomly assigned pages.
 */
public class GameMap{
    Room currentRoom;
    Stack<Room> previousRoom = new Stack<>();
    Room[] roomList = new Room[81];

    /**
     * Creates the game map, connects the rooms, assigns room descriptions,
     * places the player in the starting room, and assigns eight pages.
     *
     * @param stats the game statistics used to create the starting description
     */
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

    /**
     * Moves the player into the room directly forward, if one exists.
     * The current room is saved so the player can return to it.
     */
    public void forward(){
        if (currentRoom.forward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.forward;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    /**
     * Moves the player into the room directly backward, if one exists.
     * The current room is saved so the player can return to it.
     */
    public void backward(){
        if (currentRoom.backward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.backward;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    /**
     * Moves the player into the room directly to the left, if one exists.
     * The current room is saved so the player can return to it.
     */
    public void left(){
        if (currentRoom.left != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.left;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    /**
     * Moves the player into the room directly to the right, if one exists.
     * The current room is saved so the player can return to it.
     */
    public void right(){
        if (currentRoom.right != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.right;
        }
        else{
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    /**
     * Returns the player to the previously visited room.
     *
     * @throws java.util.EmptyStackException if there is no previous room
     */
    public void previous(){
        currentRoom = previousRoom.pop();
    }

    /**
     * Displays the current room's description or prompts the player to
     * collect a page if the current room contains one.
     *
     * @param stats the current game statistics
     * @param pages the collection of pages available in the game
     * @param rabbit the player interaction handler
     */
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

    /**
     * Randomly assigns eight different rooms to contain pages.
     * The starting room is excluded from page placement.
     */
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

    /**
     * Changes the current room's description after its page is collected.
     */
    public void removePageDesc(){
        currentRoom.desc = "there is no longer a page here.";
    }

    /**
     * Creates the description displayed when the player is in the starting room.
     *
     * @param stats the current game statistics
     * @return the starting-room message, including the number of pages collected
     */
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

    /**
     * Represents an individual room and its connections to neighboring rooms.
     * Each room also stores a description that may indicate a page is present.
     */
    private class Room{
        Room forward = null;
        Room backward = null;
        Room left = null;
        Room right = null;
        String desc = null;
        String[] possibleDesc = {
                                "desc0",
                                "desc1", 
                                "desc2",
                                "desc3",
                                "desc4",
                                "desc5",
                                "desc6",
                                "desc7",
                                "desc8",
                                "desc9"
        };
        
        /**
         * Randomly selects and assigns one of the available room descriptions.
         */
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*10)];
        }
    }
}
