public class MultiHistoryTask extends HistoryTask implements MultiTask {
    public int weeksToRepeat;
    
    public int getWeeksToRepeat() {
        return weeksToRepeat;
    }    
    
    public MultiHistoryTask(String description, int date, String book, String author, int[] chapters, int weeksToRepeat) {
        super(description, date, book, author, chapters);
        this.weeksToRepeat = weeksToRepeat;
    }    
    
    public void print() {
        super.print();
        System.out.println("Repeat for " + weeksToRepeat + " weeks.");
    }
}
