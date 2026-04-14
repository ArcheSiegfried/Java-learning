package audiodb;

import java.util.ArrayList;

public class DigitalAudiobook extends Digital implements Audiobook {
    private String narrator;

    public DigitalAudiobook(String title, String artist, ArrayList<String> genres, int runtime, String format, int size, String narrator) {
        super(title, artist, genres, runtime, format, size);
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
        System.out.println("Format: " + getFormat());
        System.out.println("Size: " + getSize() + " mb");
        System.out.println("Narrator: " + narrator);
        System.out.println("Type: digital audiobook");
    }
    
}
