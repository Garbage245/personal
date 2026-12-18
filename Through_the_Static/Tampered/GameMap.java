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
                    roomList[i].assignSpecial("vessel placeholder");
                }
                else if (i == 67 && stats.rng == 67){
                    // waterparks
                    roomList[i].assignSpecial("she wore a sweater in summer weather");
                }
                else{
                    roomList[i].assignDesc();
                }

                if (stats.chosenProxy != null){
                    roomList[stats.chosenProxy.gameID].assignSpecial("proxy");
                }
            }
            this.currentRoom = roomList[40];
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
                    // zeroRoom, vanityRoom, arkRoom, graveRoom, florisRoom
                    else if (i == 77){
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(1)[0]
                        );
                    }
                    else if (i == 33){
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(2)[0]
                        );
                    }
                    else if (i == 22){
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(3)[0]
                        );
                    }  
                    else if (i == 54){
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(4)[0]
                        );
                    }
                    else if (i == 48){
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(5)[0]
                        );
                    }
                    
                    else{
                        // assign desc using array and assignSpecial()
                        // use math.rand  * array.length to randomly pick
                        roomList[i].assignSpecial(
                            stats.chosenProxy.proxyDesc.get(0)[(int)(Math.random()*stats.chosenProxy.proxyDesc.get(0).length)]
                        ); 
                    }
                }
                this.currentRoom = roomList[stats.chosenProxy.gameID];
            }
        }
    }

    public void forward(GameStats stats, Rabbit player){
        if (currentRoom.forward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.forward;
        }
        else{
            System.out.println("======================================================================================");
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    public void backward(GameStats stats, Rabbit player){
        if (currentRoom.backward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.backward;
        }
        else{
            System.out.println("======================================================================================");
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }
    
    public void left(GameStats stats, Rabbit player){
        if (currentRoom.left != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.left;
        }
        else{
            System.out.println("======================================================================================");
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    public void right(GameStats stats, Rabbit player){
        if (currentRoom.right != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.right;
        }
        else{
            System.out.println("======================================================================================");
            System.out.println("you reach your hand out to move forward.\nbut instead of another room, you touch a wall.");
        }
    }

    public void previous(){
        currentRoom = previousRoom.pop();
    }

    public void roomDesc(GameStats stats, Pages pages, Rabbit rabbit){
        if (stats.currentMap.mapType == 0){
                if (currentRoom.desc.equals("page")){
                    // rabbit.collectPrompt(this, stats);
                    // ask if player wants to burn the page, then ask if they will collect
                    System.out.println("there is a page here.");
                    if (stats.hasLighter){
                        System.out.println("you have the lighter.");
                        System.out.println("--------------------------------------------------------------------------------------");
                        System.out.println("will you burn it?:\n(Y)es\n(N)o");
                        System.out.println("======================================================================================");
                        if (rabbit.answerPrompt().equals("Y")){
                            pages.burnPage(stats);
                            System.out.println("======================================================================================");
                            return;
                        }
                        else{
                            System.out.println("======================================================================================");
                            System.out.println("the page still remains.");
                        }
                    }
                    System.out.println("--------------------------------------------------------------------------------------");
                    System.out.println("will you collect it?:\n(Y)es\n(N)o");
                    System.out.println("======================================================================================");
                    if (rabbit.answerPrompt().equals("Y")){
                        removeItemDesc();
                        pages.getPage(stats);
                        System.out.println("======================================================================================");
                        roomDesc(stats, pages, rabbit);
                    }
                    else{
                        System.out.println("======================================================================================\n"
                                        + "there is still a page here, but you do not want it.");
                    }
                }
                else if (currentRoom.desc.equals("proxy")){
                    // print proxy dialogue and prompt
                    // proxy prompt is a one time question
                }
                else if (currentRoom.equals(roomList[40])){
                    currentRoom.desc = getSpawnDesc(stats);
                    System.out.println(currentRoom.desc);

                }
                else{
                    System.out.println(currentRoom.desc);
                }
        }
        else if (stats.currentMap.mapType == 1){
            if (currentRoom.equals(roomList[stats.chosenProxy.gameID])){
                // give room description
                // ask if player wishes to return
                    // return player to normal map. they cannot re-enter the static
                // add the zero gimmick :3
            }
            else if (currentRoom.desc.equals("lighter")){
                // rabbit.collectPrompt(this, stats);
                System.out.println("--------------------------------------------------------------------------------------");
                System.out.println("there is a lighter here.\n will you collect it?:\n(Y)es\n(N)o");
                System.out.println("======================================================================================");
                if (rabbit.answerPrompt().equals("Y")){
                    stats.hasLighter = true;
                    removeItemDesc();
                    System.out.println("======================================================================================");
                    roomDesc(stats, pages, rabbit);
                }
                else{
                    System.out.println("======================================================================================\n"
                                        + "there is still a lighter here, but you do not want it.");
                }

            }
            else{
                    System.out.println(currentRoom.desc);
                }
        }
    }

    public void removePageDesc(){
        currentRoom.desc = "there is no longer a page here.";
    }

    // remove item? instead of removePageDesc
    // say there is no longer [itemName] based on currentRoom.desc since the desc just says
    // "page" or "lighter"
    public void removeItemDesc(){
        currentRoom.desc = "whatever you have found in this room has left with you.\nuse it well.\nit is now your implement.";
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
            return "======================================================================================\n"
                    + "welcome, rabbit. i assume you already know what to do, so i shall leave you to it.";
        }
    }

    public String getDesc(){
        return currentRoom.desc;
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
        // String[] possibleHellDesc = {};
        
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*10)];
        }

        public void assignSpecial(String input){
            desc = input;
        }
    }
}
