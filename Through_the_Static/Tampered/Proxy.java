
import java.util.ArrayList;
public class Proxy{
    // proxy actions in a room
    // maybe make a currentProxy variable
    // use current variable to determine which proxy gets made, if any are made
    // room description will be set to "proxy"
    String name;
    int gameID;
    ArrayList<String[]> proxyDesc = new ArrayList<>();
    boolean staticEntry;

    // emptyRoom, zeroRoom, vanityRoom, arkRoom, graveRoom, florisRoom
    String[][] zeroDesc = {
        // Empty Rooms
        {"placeholder", "placeholder"},
        // Zero's Room
        {"1"},
        // Vanity's Room
        {"2"},
        // Ark's Room
        {"3"},
        // Gravedigger's Room
        {"4"},
        // The Nursery
        {"5"}
    };

    String[][] vanityDesc = {
        // Empty Rooms
        {"placeholder", "placeholder"},
        // Zero's Room
        {"10"},
        // Vanity's Room
        {"2"},
        // Ark's Room
        {"3"},
        // Gravedigger's Room
        {"4"},
        // The Nursery
        {"5"}
    };

    String[][] arkDesc = {
        // Empty Rooms
        {"placeholder", "placeholder"},
        // Zero's Room
        {"1"},
        // Vanity's Room
        {"2"},
        // Ark's Room
        {"3"},
        // Gravedigger's Room
        {"4"},
        // The Nursery
        {"5"}
    };

    String[][] graveDesc = {
        // Empty Rooms
        {"placeholder", "placeholder"},
        // Zero's Room
        {"1"},
        // Vanity's Room
        {"2"},
        // Ark's Room
        {"3"},
        // Gravedigger's Room
        {"4"},
        // The Nursery
        {"5"}
    };


    // or make desc lists for each proxy. that way zero's dialogue can be split using "\n"
    // everyone's dialogue will be referred to by index

    // make a message that says "you enter the static with [proxy.name] as your guide."
    // print message when loading into static, then movement prompt. do not print roomDesc

    public Proxy(String input, int num){
        name = input;
        gameID = num;

        if (name.equals("Zero")){
            for (String[] desc : zeroDesc){
            proxyDesc.add(desc);
            }
        }
        else if (name.equals("Vanity, Angel of Static")){
            for (String[] desc : vanityDesc){
            proxyDesc.add(desc);
            }
            // handle vanity's differing descs here?
        }
        else if (name.equals("Ark")){
            for (String[] desc : arkDesc){
            proxyDesc.add(desc);
            }
        }
        else if (name.equals("Gravedigger")){
            for (String[] desc : graveDesc){
            proxyDesc.add(desc);
            }
        }
    }

    // proxyDialogue()

    // proxyPrompt?

    // when in a proxy's static room, they will ask the player if they wish to leave
        // zero's description for her room will have a gimmick. after the player either fails or succeeds, she will say
        // a happy line or an upset line before prompting the player about leaving

    // Angel of Static's room has 3 possible dialogue options (when chosenProxy is vanity)
}
