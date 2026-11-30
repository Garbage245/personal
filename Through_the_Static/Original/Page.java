/**
 * Represents an individual page collected by the player.
 * Each page contains a message that can be retrieved.
 */
public class Page{
    String message;

    /**
     * Creates a page containing the specified message.
     *
     * @param input the message to store in the page
     */
    public Page(String input){
        message = input;
    }

    /**
     * Retrieves the message stored in this page.
     *
     * @return the page's message
     */
    public String getMessage(){
        return message;
    }
}
