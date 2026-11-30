public class Items{
    // wrapper class to let the inventory hold multiple types of objects
    // change page1-page8 into objects of class Item
    // now anything is an item and can fit into the inventory
    String data;

    public Items(String input){
        data = input;
    }

    public String getData(){
        return data;
    }
}
