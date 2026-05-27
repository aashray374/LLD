package LLD.BehavioralPatterns.iterator;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    public List<String> songs;
    private Iterator playlisIterator;

    public Playlist(){
        songs = new ArrayList<>();
        songs.add("a");
        songs.add("a1");
        songs.add("a2");
        songs.add("a3");
        songs.add("a4");
        songs.add("a5");
    }

    public void setIterator(Iterator playlistIterator){
        this.playlisIterator = playlistIterator;
    }

    public Boolean hasNext(){
        return playlisIterator.hasNext();
    }

    public String next(){
        return playlisIterator.next();
    }
}
