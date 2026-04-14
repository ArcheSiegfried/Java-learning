package audiodb;

import java.util.ArrayList;

public abstract class Audio {
    /*
     * Audio stores fields shared by Vinyl, CD and Digital:
     * title, artist, genres and runtime.
     * Keeping these in one superclass removes repeated declarations,
     * constructors and getters from each concrete media class.
     * This class is abstract because "Audio" is a general concept here;
     * the collection should contain specific media types, not plain Audio objects.
     */
    protected String title;
    protected String artist;
    protected ArrayList<String> genres;
    protected int runtime;

    public Audio(String title, String artist, ArrayList<String> genres, int runtime) {
        this.title = title;
        this.artist = artist;
        this.genres = genres;
        this.runtime = runtime;
    }

    public Audio() {
    }

    public String getTitle() {
        return title;
    }

    public String getArtist(){
        return artist;
    }

    public ArrayList<String> getGenres(){
        return genres;
    }

    public int getRuntime(){
        return runtime;
    }

    public void print(){
        System.out.println("Title: " + title);
        System.out.println("Artist: " + artist);
        System.out.println("Genres: " + String.join(", ", genres));
        System.out.println("Runtime: " + runtime + " minutes");
    }
}
