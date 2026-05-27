package LLD.BehavioralPatterns.iterator;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        Iterator simpleIterator = new SimpleIterator(playlist);
        Iterator randomIterator = new RandomIterator(playlist);

        playlist.setIterator(simpleIterator);

        while(playlist.hasNext()){
            System.out.println(playlist.next());
        }


        playlist.setIterator(randomIterator);
        while(playlist.hasNext()){
            System.out.println(playlist.next());
        }
    }
}
