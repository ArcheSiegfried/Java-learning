package audiodb;

import java.util.ArrayList;

public class Digital extends Audio {
    private String format;
    private int size;

    public Digital(String title, String artist, ArrayList<String> genres, int runtime, String format, int size) {
        super(title, artist, genres, runtime);
        this.format = format;
        this.size = size;
    }

    public String getFormat() {
        return format;
    }

    public int getSize() {
        return size;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Format: " + format);
        System.out.println("Size: " + size + " mb");
        System.out.println("Type: digital audio");
    }
}
