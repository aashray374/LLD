package LLD.CreationalPatterns.factory;

public class SMSNotifer implements Notifier{

    @Override
    public void sendNotification(){
        System.out.println("Sending notification via sms");
    }
}