import java.util.ArrayList;
import java.util.Arrays;
public class scratch{
    static ArrayList<String[]> testerr = new ArrayList<>();
    static String[][] seliDesc = {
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
    public static void main(){
        for (String[] thing : seliDesc){
            testerr.add(thing);
        }
        System.out.println(testerr.get(0).length);
    }
        
}