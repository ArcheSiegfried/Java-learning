package audiodb;

import java.util.ArrayList;

public class CD extends Audio {
    private String format;
    private int discs;  

    public CD(String title, String artist, ArrayList<String> genres, int runtime, String format, int discs) {
        super(title, artist, genres, runtime);
        this.format = format;
        this.discs = discs;
    }

    public String getFormat() {
        return format;
    }

    public int getDiscs() {
        return discs;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Discs: " + discs);
        System.out.println("Format: " + format);
        System.out.println("Type: CD");
    }
}
