package BehavioralPatterns.observer;
import java.util.ArrayList;
import java.util.List;

public class YoutubeChannelImpl implements YoutubeChannel {

    public List<Subscriber> subscribers;
    public String video;

    public YoutubeChannelImpl(){
        subscribers = new ArrayList<>();
    }


    @Override
    public void addSubscriber(Subscriber subscriber){
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(Subscriber subscriber){
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscriber(){
        for(Subscriber s : subscribers){
            s.update(video);
        }
    }

    public void uploadVideo(String video){
        this.video = video;
        notifySubscriber();
    }
    
}
