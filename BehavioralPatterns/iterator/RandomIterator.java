package LLD.BehavioralPatterns.iterator;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RandomIterator implements Iterator {
    private Playlist playlist;
    Set<Integer> m = new HashSet<>();

    public RandomIterator(Playlist playlist){
        this.playlist = playlist;
    }

    @Override
    public Boolean hasNext(){
        return m.size()<playlist.songs.size();
    }

    @Override
    public String next(){
        Random rand = new Random();
        int index = rand.nextInt(playlist.songs.size());
        while(m.contains(index)){
            index = rand.nextInt(playlist.songs.size());
        }

        m.add(index);
        return playlist.songs.get(index);
    }
}
