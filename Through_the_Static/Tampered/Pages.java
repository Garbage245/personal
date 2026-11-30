import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Queue;
public class Pages{
    ArrayList<Items> pageList;
    Queue<Items> pageOrder = new LinkedList<>();

    public Pages(){
        Items page1 = new Items("OH, HEY, YOU FOUND ALL EIGHT PAGES.");
        Items page2 = new Items("LOOK AT YOU GO, RABBIT.");
        Items page3 = new Items("*GREAT* FUCKING JOB, REALLY.");
        Items page4 = new Items("I’M SURPRISED YOU ACTUALLY COMPREHENDED BASIC INSTRUCTIONS.");
        Items page5 = new Items("I’D SAY I’M IMPRESSED, BUT EVEN A STUNTED BABY COULD SOLVE THIS");
        Items page6 = new Items("THE STATIC AWAITS YOUR ANSWER TO ITS CALL.");
        Items page7 = new Items("*THEY* ARE WAITING FOR YOU.");
        Items page8 = new Items("ANYFUCKINGWAYS, CONTINUE ON YOUR SORRY PATH. ");
        pageList = new ArrayList<>(List.of(page1, page2, page3, page4, page5, page6, page7, page8));
        for (Items currentPage : pageList){
            pageOrder.add(currentPage);
        }
    }

    public void getPage(GameStats stats){
        // pageOrder.poll() to add page to inventory
        Items currentPage = pageOrder.poll();
        int slot = stats.inventory.size() + 1;
        stats.inventory.put(slot, currentPage);
        stats.pagesCollected += 1;
    }

    public int compare(Items alpha, Items beta, int num){
        if (alpha.data.length() % num < beta.data.length() % num){
            return -1;
        }
        if (alpha.data.length() % num > beta.data.length() % num){
            return 1;
        }
        return 0;
    }
}
