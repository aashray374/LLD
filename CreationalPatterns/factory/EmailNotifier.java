package LLD.CreationalPatterns.factory;

public class EmailNotifier implements Notifier{

    @Override
    public void sendNotification(){
        System.out.println("Sending notification via email");
    }
}