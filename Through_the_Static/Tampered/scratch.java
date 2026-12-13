import java.util.ArrayList;
public class scratch{
    static ArrayList<String[]> testerr = new ArrayList<>();
    static String[][] seliDesc = {
            // Empty Rooms
            {"placeholder1", "placeholder2"},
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
        System.out.println(testerr.get(0)[(int)(Math.random()*testerr.get(0).length)]);
    }
        
}