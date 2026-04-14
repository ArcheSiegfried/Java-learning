public class MultiCSTask extends CSTask implements MultiTask {
    public int weeksToRepeat;
    
    public int getWeeksToRepeat() {
        return weeksToRepeat;
    }
    
    public MultiCSTask(String description, int date, int problemSheet, int[] problems, int weeksToRepeat) {
        super(description, date, problemSheet, problems);
        this.weeksToRepeat = weeksToRepeat;
    }    
    
    public void print() {
        super.print();
        System.out.println("Repeat for " + weeksToRepeat + " weeks.");
    }
}
