package BehavioralPatterns.observer;

public class YoutubeSubscriber implements Subscriber {

    public String name;

    public YoutubeSubscriber(String name){
        this.name = name;
    }

    @Override
    public void update(String video){
        System.out.println(this.name + " is watching video "+ video);
    }
    
}
