package BehavioralPatterns.observer;

public interface YoutubeChannel {
    public void addSubscriber(Subscriber subscriber);
    public void removeSubscriber(Subscriber subscriber);
    public void notifySubscriber();
}
