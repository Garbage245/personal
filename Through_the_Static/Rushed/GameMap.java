import java.util.Stack;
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
            
            if (i == 40){
                roomList[i].desc = getSpawnDesc(stats);
            }
            else if (i == 3 || i == 9 || i == 17 ||  i == 43 || i == 56 || i == 62 || i == 66 || i == 72){
                roomList[i].assignSpecial("page");
            }
            else if (i == 4){
                roomList[i].assignSpecial("lighter");
            }
            else if (i == 22){
                roomList[i].assignSpecial(
                    "Oh no, It's just as I feared.\n"
                    + "Ark is the owner of this room here.\n"
                    + "Can we please just go into the next room and stay clear?\n"
                    + "The one known as Ark is quite awfully weird."
                );
            }
            else if (i == 33){
                roomList[i].assignSpecial(
                    "The angel lives here, did you know that?\n"
                    + "She chose to manifest her room in the form of a theatre.\n"
                    + "To be or not to be, that is the question.\n"
                    + "Let us leave now before she finds us in this direction."
                );
            }
            else if (i == 48){
                roomList[i].assignSpecial(
                    "Look alive, my friend, this is the nursery.\n"
                    + "It holds all the broken dreams and forgotten memories of the Holmwoods.\n"
                    + "Over here is dear Floris... Or what remains of dear Floris.\n"
                    + "It is sad to see them rot away without their beloved by their side.\n"
                    + "Oh and here is little Rosalie's dilapidated crib.\n"
                    + "I still remember the day Floris was tossed in here like it was yesterday."
                );
            }
            else if (i == 54){
                roomList[i].assignSpecial(
                    "Gravedigger's room reeks of death and doom.\n"
                    + "From the shovels to the tombs,\n"
                    + "His demeanor always gave off such gloom.\n"
                    + "Hurry now, before he digs a grave for us soon."
                );
            }
            else if (i == 77){
                roomList[i].assignSpecial(
                    "This room belongs to dear Zero!\n"
                    + "She's always been my favorite to watch.\n"
                    + "I'm not so sure about the other sprites.\n"
                    + "Don't tell them I said that or they'll hang me for life."
                );
            }
            else if (i == 67 && stats.rng % 2 == 0){
                roomList[i].assignSpecial("parx");
            }
            else if (i == 80){
                roomList[i].assignSpecial(
                        "Oh. It seems we have reached *his* cabin.\n"
                        + "I would advise you not go inside in fear of what would happen.\n"
                        + "His search for heaven has all but consumed him.\n"
                        + "The air around him has always been quite grim."
                );
            }
            else{
                roomList[i].assignDesc();
            }
        }
        this.currentRoom = roomList[40];
    }

    public void forward(){
        if (currentRoom.forward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.forward;
            System.out.print("\033[2J");
        }
        else{
            System.out.print("\033[2J");
            System.out.println("======================================================================================");
            System.out.println("You move your hand in front of you.\nBut instead of another room, you touch a wall.");
        }
    }
    
    public void backward(){
        if (currentRoom.backward != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.backward;
            System.out.print("\033[2J");
        }
        else{
            System.out.print("\033[2J");
            System.out.println("======================================================================================");
            System.out.println("You hold your hand out behind you.\nBut instead of another room, you touch a wall.");
        }
    }
    
    public void left(){
        if (currentRoom.left != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.left;
            System.out.print("\033[2J");
        }
        else{
            System.out.print("\033[2J");
            System.out.println("======================================================================================");
            System.out.println("You stretch your hand out to your left.\nBut instead of another room, you touch a wall.");
        }
    }

    public void right(){
        if (currentRoom.right != null){
            previousRoom.push(currentRoom);
            currentRoom = currentRoom.right;
            System.out.print("\033[2J");
        }
        else{
            System.out.print("\033[2J");
            System.out.println("======================================================================================");
            System.out.println("You stretch your hand out to your right.\nBut instead of another room, you touch a wall.");
        }
    }

    public void previous(){
        currentRoom = previousRoom.pop();
        System.out.print("\033[2J");
    }

    public void roomDesc(GameStats stats, Pages pages, Rabbit rabbit){
        if (currentRoom.desc.equals("page")){
            System.out.println("There is a page here.");
            if (stats.hasLighter){
                System.out.println("You have the lighter.");
                System.out.println("--------------------------------------------------------------------------------------");
                System.out.println("Will you burn it?\n(Y)es\n(N)o");
                System.out.println("======================================================================================");
                if (rabbit.answerPrompt().equals("Y")){
                    pages.burnPage(stats);
                    System.out.println("======================================================================================");
                    return;
                }
                else{
                    System.out.println("======================================================================================");
                    System.out.println("The page still remains.");
                }
            }
            System.out.println("--------------------------------------------------------------------------------------");
            System.out.println("Will you collect it?\n(Y)es\n(N)o");
            System.out.println("======================================================================================");
            if (rabbit.answerPrompt().equals("Y")){
                removeItemDesc();
                pages.getPage(stats);
                System.out.println("======================================================================================");
                if (stats.pagesCollected + stats.pagesBurned != 8){
                    roomDesc(stats, pages, rabbit);
                }
                
            }
            else{
                System.out.println("======================================================================================\n"
                                + "There is still a page here, but you do not want it.");
            }
        }
        else if (currentRoom.desc.equals("lighter")){
                // System.out.println("--------------------------------------------------------------------------------------");
                System.out.println("There is a lighter here.");
                System.out.println("--------------------------------------------------------------------------------------");
                System.out.println("Will you collect it?\n(Y)es\n(N)o");
                System.out.println("======================================================================================");
                if (rabbit.answerPrompt().equals("Y")){
                    stats.hasLighter = true;
                    removeItemDesc();
                    System.out.println("======================================================================================");
                    if (stats.pagesCollected + stats.pagesBurned != 8){
                        roomDesc(stats, pages, rabbit);
                    }
                }
                else{
                    System.out.println("======================================================================================\n"
                                        + "There is still a lighter here, but you do not want it.");
                }

        }
        else if (currentRoom.equals(roomList[40])){
            currentRoom.desc = getSpawnDesc(stats);
            System.out.println(currentRoom.desc);

        }
        else if (currentRoom.desc.equals("parx")){
            System.out.println("There is a sweater on the ground. it is funeral grey. Will you wear it?");
            if (rabbit.answerPrompt().equals("Y")){
                System.out.println("You don the sweater. Red and yellow threads begin to wrap around your ankle and you are suddenly yanked forwards. You are now being dragged by a car on a dark road. Wait, who's driving the car?");
            }
            else{
                System.out.println("It walked away and you did not get its name.");
            }
            System.out.println("The vessel must've left this here.\nIt always goes 'Waterparks this' and 'Waterparks that.'\n Just carry on with your task.");
            roomList[67].assignDesc();
        }
        else{
            System.out.println(currentRoom.desc);
        }
    }


    public void removeItemDesc(){
        currentRoom.desc = "Whatever you have found in this room has left with you.\nUse it well, dear friend.";
    }


    public String getSpawnDesc(GameStats stats){
        // return number of pages
        if (stats.steps != 0){
            String desc = 8 - stats.pagesCollected + stats.pagesBurned + " pages remain.\n";
            desc += "I hope you know what you are doing.\n";
            desc += "If you take too much time, you might go insane.";
            return desc;
        }
        else{
            return "======================================================================================\n" +
                    "Welcome, rabbit.\nAre you ready to play with me in the static?\nThere are 8 pages, so I hope we will not be here for ages.";
        }
    }

    private class Room{
        Room forward = null;
        Room backward = null;
        Room left = null;
        Room right = null;
        String desc = null;
        String[] possibleDesc = {
                                "There are trees for as far as you can see.",
                                "All you can see are trees.\nOr so that is what you think.", 
                                "Are the things I tell you truly here in front of you?",
                                "You saw a figure.\nIt is only a tree.",
                                "You thought you saw something stare at you in the distance, but only for a moment.",
                                "Is this what you want to do, rabbit?",
                                "Do you know who you are?",
                                "If I told you this was not a forest, would you believe me?",
                                "The forest stretches on and on.\nIs this even a forest?",
                                "You cannot see the end of the forest.\nHow does this make you feel?",
                                "It has seen all of your actions.",
                                "You hear a voice whisper to you:\n\"Why did you join these trials?\"",
                                "Another sprite stares at you, its eyes hollow as if it witnessed something disturbing.",
                                "The voices go on for as long as the trees do.",
                                "You thought you saw something stare at you in the distance, but it's just Jeremy!",
                                "The forest is listening to you.",
                                "A voice calls to you:\n\"Are you on your way to heaven?\"",
                                "Laughter fills the air around you, hehehe."
        };
        
        public void assignDesc(){
            desc = possibleDesc[(int)(Math.random()*possibleDesc.length)];
        }

        public void assignSpecial(String input){
            desc = input;
        }
    }
}
