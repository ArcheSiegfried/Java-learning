package audiodb;

import java.util.ArrayList;

public class Vinyl extends Audio{
    private int rpm;

    public Vinyl(String title, String artist, ArrayList<String> genres, int runtime, int rpm) {
        super(title, artist, genres, runtime);
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("RPM: " + rpm);
        System.out.println("Type: vinyl");
    }
}
    

