public class Pages{
    int currentPage;
    
    Page[] habitPages = {
        new Page("OH, HEY, YOU FOUND ALL EIGHT PAGES."),
        new Page("LOOK AT YOU GO, RABBIT."),
        new Page("*GREAT* FUCKING JOB, REALLY."),
        new Page("I'M SURPRISED YOU ACTUALLY COMPREHENDED BASIC INSTRUCTIONS."),
        new Page("I'D SAY I'M IMPRESSED, BUT EVEN A STUNTED BABY COULD SOLVE THIS"),
        new Page("THE STATIC AWAITS YOUR ANSWER TO ITS CALL."),
        new Page("*THEY* ARE WAITING FOR YOU."),
        new Page("ANYFUCKINGWAYS, CONTINUE ON YOUR SORRY PATH.")
    };

    Page[] slenderPages = {
        new Page("so you have found them all."),
        new Page("excellent work, rabbit"),
        new Page("*truly*, i commend you"),
        new Page("i am pleased that you have made it to this point."),
        new Page("not many rabbits could do it."),
        new Page("the static awaits your answer to its call."),
        new Page("*heaven* is waiting for you, and so am i."),
        new Page("do not waver on your path to salvation.")
    };


    public Pages(){
        currentPage = 0;
    }

    public void getPage(GameStats stats){
        stats.pageInventory.add(habitPages[currentPage]);
        stats.pagesCollected += 1;
        currentPage += 1;
    }

    public void burnPage(GameStats stats){
        stats.pageInventory.add(slenderPages[currentPage]);
        stats.pagesBurned += 1;
        currentPage += 1;
    }
}
