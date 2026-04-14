package audiodb;

import java.util.ArrayList;

public class CDAudiobook extends CD implements Audiobook {
    private String narrator;

    public CDAudiobook(String title, String artist, ArrayList<String> genres, int runtime, String format, int discs, String narrator) {
        super(title, artist, genres, runtime, format, discs);
        this.narrator = narrator;
    }

    @Override    
    public String getAuthor() {
        return getArtist(); //use the getArtist() in audio;
}

    @Override
    public String getNarrator() {
        return narrator;
    }

    @Override
    public void print() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + getArtist()); //different, not artist but author, but we can use getArtist() in audio;
        System.out.println("Genres: " + String.join(", ", genres));
        System.out.println("Runtime: " + runtime + " minutes");
        System.out.println("Discs: " + getDiscs());
        System.out.println("Format: " + getFormat());
        System.out.println("Narrator: " + narrator);
        System.out.println("Type: CD audiobook");
    }
}
