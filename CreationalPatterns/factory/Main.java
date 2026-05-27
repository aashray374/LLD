package LLD.CreationalPatterns.factory;

public class Main {
    public static void main(String[] args) {
        Notifier notifier = NotifierFactory.getNotifier("Email");
        notifier.sendNotification();
    }
}
