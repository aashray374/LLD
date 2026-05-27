package LLD.BehavioralPatterns.iterator;

public class SimpleIterator implements Iterator{
    private Playlist playlist;
    private int index;

    public SimpleIterator(Playlist playlist){
        this.playlist = playlist;
        index = 0;
    }

    @Override
    public Boolean hasNext(){
        return index<playlist.songs.size();
    }
    

    @Override
    public String next(){
        return playlist.songs.get(index++);
    }
}
