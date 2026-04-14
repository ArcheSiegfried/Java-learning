package audiodb;

import java.util.ArrayList;

public class AudioDB {
    private ArrayList<Audio> audioList;
    
    public AudioDB() {
        audioList = new ArrayList<>();
    }
    
    public void add(Audio b) { //check if is empty. if yes, just add in it.
        if (audioList.isEmpty()) {
            audioList.add(b);
            return;
        }
    // if not empty, compare the title of the audio media to be added with the title of each audio media in the list.

        for (int i = 0; i < audioList.size(); i++) {
        Audio a = audioList.get(i);  //get the audio media in the list one by one and compare the title with the title of the audio media to be added. use the index is much easier.

        if (a.getTitle().compareTo(b.getTitle()) > 0) {
            audioList.add(i, b);
            return;
        } else if (a.getTitle().compareTo(b.getTitle()) == 0) {
            System.out.println("Audio media with the same title already exists in the database.");
            return;
        }
    }
    audioList.add(b); //if there is no audio media in the list with the same title and the title of the audio media to be added is greater than the title of all audio media in the list, add the audio media to the end of the list.
}

    
    public void printList(ArrayList<Audio> audioList) {
        for (Audio a : audioList) {
            a.print(); //just print.
            System.out.println(); //add a blank line between each audio media for better readability as the output model shows.
        }
    }
    
    public ArrayList<Audio> getAllAudio() {
        return audioList;
    }

    public ArrayList<Audio> getAudioMediaByTitle(String title) {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if (a.getTitle().toLowerCase().contains(title.toLowerCase())) { // in that way, make it to lower case, we can ignore the case-caused effect.
                result.add(a);
            }
        }
        return result;
    }
    
    public ArrayList<String> getAllGenres() {
        ArrayList<String> genres = new ArrayList<>();
        for (Audio a : audioList) {  // for each audio in the list, get the genres of the audio and add them to the genres list if they are not already in the genres list.
            for (String genre : a.getGenres()) {
                if (!genres.contains(genre)) { //make sure that the genre doesnt emerge in the genres list until now.
                    genres.add(genre);
                }
            }
        }
        return genres;
    }
    
    public ArrayList<Audio> getAudioMediaByGenre(String genre) {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if (a.getGenres().contains(genre)) { // if the genres of the audio media contains the genre to be searched, add the audio media to the result list.
                result.add(a);
            }
        }
        return result;
    }
    
    public ArrayList<Audio> getPhysicalMedia() {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if ((a instanceof Vinyl) || (a instanceof CD)) { // if the audio media is an instance of Vinyl or CD, add it to the result list.
                result.add(a);
            }
        }
        return result;
    }
    
    public ArrayList<Audio> getDigitalMedia() {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if ((a instanceof Digital)) { // if the audio media is an instance of Digital, add it to the result list.
                result.add(a);
            }
        }
        return result;
    }
    
    public ArrayList<Audio> getMusicByArtist(String artist) {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if (!(a instanceof Audiobook)) { // if the audio media is not an instance of Audiobook, check if the artist of the audio media matches the artist to be searched. if yes, add the audio media to the result list.
                if (a.getArtist().toLowerCase().contains(artist.toLowerCase())) { // in that way, make it to lower case, we can ignore the case-caused effect.
                    result.add(a);
                }
            }
        }
        return result;
        
    }
    
    public ArrayList<Audio> getBooksByAuthorNarrator(String name) {
        ArrayList<Audio> result = new ArrayList<>();
        for (Audio a : audioList) {
            if (a instanceof Audiobook) { // if the audio is an instance of Audiobook, check if the author or narrator of the audio media matches the name to be searched. if yes, add the audio media to the result list.
                Audiobook ab = (Audiobook) a; // as we used the a as a audio before, right now we need to cast the audio to an Audiobook object so that we can use the getAuthor() and getNarrator() methods in the Audiobook interface.
                if (ab.getAuthor().toLowerCase().contains(name.toLowerCase()) || ab.getNarrator().toLowerCase().contains(name.toLowerCase())) { // in that way, make it to lower case, we can ignore the case-caused effect.
                    result.add(a);
                }
            }
        }
        return result;
    }
}
