package BehavioralPatterns.observer;

public class Main {
  public static void main(String[] args) {
    YoutubeChannelImpl channel = new YoutubeChannelImpl();

    YoutubeSubscriber alice = new YoutubeSubscriber("Alice");
    YoutubeSubscriber bob = new YoutubeSubscriber("Bob");
    PushNotificationSubscriber john = new PushNotificationSubscriber("john's iphone");
    EmailSubscriber toni = new EmailSubscriber("Tony@ironman.com");
    channel.addSubscriber(alice);
    channel.addSubscriber(bob);
    channel.addSubscriber(john);
    channel.addSubscriber(toni);


    channel.uploadVideo("Hello World");

    channel.removeSubscriber(bob);
    channel.uploadVideo("dlroW olleH");

  }
}
