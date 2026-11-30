import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Queue;

/**
 * Manages the eight pages available in the game.
 * Pages are sorted and placed into a queue before being added
 * to the player's inventory when collected.
 */
public class Pages{
    ArrayList<Page> pageList;
    Queue<Page> pageOrder = new LinkedList<>();

    /**
     * Creates the eight pages, sorts them, and adds them to the
     * collection queue in their sorted order.
     */
    public Pages(){
        Page page1 = new Page("THIS IS THE FIRST MESSAGE.");
        Page page2 = new Page("THIS IS THE SECOND MESSAGE.");
        Page page3 = new Page("THIS IS THE THIRD MESSAGE.");
        Page page4 = new Page("THIS IS THE FOURTH MESSAGE.");
        Page page5 = new Page("THIS IS THE FIFTH MESSAGE.");
        Page page6 = new Page("THIS IS THE SIXTH MESSAGE.");
        Page page7 = new Page("THIS IS THE SEVENTH MESSAGE.");
        Page page8 = new Page("THIS IS THE EIGTH MESSAGE.");
        pageList = new ArrayList<>(List.of(page1, page2, page3, page4, page5, page6, page7, page8));
        sortPages();
        for (Page currentPage : pageList){
            pageOrder.add(currentPage);
        }
    }

    /**
     * Removes the next page from the queue and adds it to the player's
     * inventory. The total number of collected pages is also increased.
     *
     * @param stats the game statistics and inventory to update
     */
    public void getPage(GameStats stats){
        // pageOrder.poll() to add page to inventory
        Page currentPage = pageOrder.poll();
        int slot = stats.inventory.size() + 1;
        stats.inventory.put(slot, currentPage);
        stats.pagesCollected += 1;
    }

    /**
     * Sorts the pages using bubble sort and the remainder of each
     * message's length divided by a randomly selected number.
     *
     * @return the sorted list of pages
     */
    public ArrayList<Page> sortPages(){
        int num = (int)(Math.random() * (9 - 3 + 1)) + 3;
        for(int stopIndex = pageList.size() -1; stopIndex > 0; stopIndex--) {
            for (int index = 0; index < stopIndex; index++) {
                if (compare(pageList.get(index), pageList.get(index+1), num) > 0) {
                    Page temp = pageList.get(index);
                    pageList.set(index, pageList.get(index+1));
                    pageList.set(index + 1, temp);
                }
            }
        }
        return pageList;
    }

    /**
     * Compares two pages based on the remainders of their message lengths
     * when divided by the supplied number.
     *
     * @param alpha the first page to compare
     * @param beta the second page to compare
     * @param num the number used to calculate the remainders
     * @return a negative value if alpha comes first, a positive value if beta
     *         comes first, or zero if their remainders are equal
     */
    public int compare(Page alpha, Page beta, int num){
        if (alpha.message.length() % num < beta.message.length() % num){
            return -1;
        }
        if (alpha.message.length() % num > beta.message.length() % num){
            return 1;
        }
        return 0;
    }
}
