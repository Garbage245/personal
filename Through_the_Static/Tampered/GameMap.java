import java.util.Stack;
public class GameMap{
    Room currentRoom;
    Stack<Room> previousRoom = new Stack<>();
    Room[] roomList = new Room[81];
    int mapType;

    // maybe the static spawns based on which proxy is there? cuz if there's no proxy how will it
    // pick descriptions?
    public GameMap(GameStats stats, int type){
        mapType = type;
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
                else if (i == 3 || i == 9 || i == 17 ||  i == 43 || i == 56 || i == 62 || i == 66 || i == 72){
                    // set all page rooms to have a page
                    roomList[i].assignSpecial("page");
                }
                else if (i == 1 && stats.rng == 1){
                    // vessel room
                    // pick from two dialogue options
                }
                else{
                    roomList[i].assignDesc();
                }

                if (stats.chosenProxy != null){
                    roomList[stats.chosenProxy.roomNum].assignSpecial("proxy");
                }
                
            }
        }
        else if (mapType == 1){
            if (stats.chosenProxy != null){
                // make static map if a proxy was made
                // if a proxy is made, change the corresponding forestMap and staticMap room desc
                // add lighter to room 4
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

                    if (i == 4){
                        roomList[i].assignSpecial("lighter");
                    }
                    if (i == 77 || i == 33 || i == 22 || i == 54 || i == 48){
                        // zeroRoom, vanityRoom, arkRoom, graveRoom, florisRoom
                        // skip these rooms, the proxyDesc array will be used in the block after
                        continue;
                    }
                    else{
                        // assign desc using array and assignSpecial()
                        // use math.rand  * array.length to randomly pick
                        // make conditions that pick the corresponding proxy
                        if (stats.chosenProxy.name.equals("Zero")){
                            roomList[i].assignSpecial(
                                stats.chosenProxy.zeroDesc[0][(int)(Math.random()*stats.chosenProxy.zeroDesc[0].length)]
                            );
                        }
                        else if (stats.chosenProxy.name.equals("Vanity, Angel of Static")){
                            roomList[i].assignSpecial(
                                stats.chosenProxy.vanityDesc[0][(int)(Math.random()*stats.chosenProxy.vanityDesc[0].length)]
                            );
                        }
                        else if (stats.chosenProxy.name.equals("Ark")){
                            roomList[i].assignSpecial(
                                stats.chosenProxy.arkDesc[0][(int)(Math.random()*stats.chosenProxy.arkDesc[0].length)]
                            );
                        }
                        else if (stats.chosenProxy.name.equals("Gravedigger")){
                            roomList[i].assignSpecial(
                                stats.chosenProxy.graveDesc[0][(int)(Math.random()*stats.chosenProxy.graveDesc[0].length)]
                            );
                        }
                        
                    }
                    
                }
                // assign specific room desc based on chosenProxy.name
                // assign proxy rooms and floris
                if (stats.chosenProxy.name.equals("Zero")){
                    roomList[77].assignSpecial(
                        null
                    );
                    roomList[33].assignSpecial(
                        null
                    );
                    roomList[22].assignSpecial(
                        null
                    );
                    roomList[54].assignSpecial(
                        null
                    );
                    roomList[48].assignSpecial(
                        null
                    );
                }
                else if (stats.chosenProxy.name.equals("Vanity, Angel of Static")){
                    roomList[77].assignSpecial(null);
                    roomList[33].assignSpecial(null);
                    roomList[22].assignSpecial(null);
                    roomList[54].assignSpecial(null);
                    roomList[48].assignSpecial(null);
                }
                else if (stats.chosenProxy.name.equals("Ark")){
                    roomList[77].assignSpecial(null);
                    roomList[33].assignSpecial(null);
                    roomList[22].assignSpecial(null);
                    roomList[54].assignSpecial(null);
                    roomList[48].assignSpecial(null);
                }
                else if (stats.chosenProxy.name.equals("Gravedigger")){
                    roomList[77].assignSpecial(null);
                    roomList[33].assignSpecial(null);
                    roomList[22].assignSpecial(null);
                    roomList[54].assignSpecial(null);
                    roomList[48].assignSpecial(null);
                }
                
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
        // has lighter boolean?
        if (stats.currentMap.mapType == 0){
                if (currentRoom.desc.equals("page")){
            // if currentRoom.desc.equals("page") && !(inventory contains "lighter")
                rabbit.collectPrompt(this, stats, pages);
            }
            // if currentRoom.desc.equals("page") && inventory contains "lighter"
                // if player burns a page, change all empty room descs to hell dialogue
            // if currentRoom.desc.equals("proxy"), print proxy dialogue and prompt
                // proxy prompt is a one time question
            else if (currentRoom.equals(roomList[40])){
                currentRoom.desc = getSpawnDesc(stats);
                System.out.println(currentRoom.desc);

            }
            else{
                System.out.println(currentRoom.desc);
            }
        }
        else if (stats.currentMap.mapType == 1){
            // add proxy conditional
                // ask if player wants to burn the page, then ask if they will collect 
                // return player to normal map. they cannot re-enter the static
            // add ligther conditional
            // else print generic staticRoomDesc
        }
    }

    public void removePageDesc(){
        currentRoom.desc = "there is no longer a page here.";
    }

    // remove item? instead of removePageDesc
    // say there is no longer [itemName] based on currentRoom.desc since the desc just says
    // "page" or "lighter"
    public void removeItemDesc(){
        currentRoom.desc = "whatever you have found in this room has left with you. use it well. it is now your implement.";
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
        String[] possibleHellDesc = {};
        
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*10)];
        }

        public void assignSpecial(String input){
            desc = input;
        }
    }
}
