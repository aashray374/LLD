package LLD.CreationalPatterns.factory;

public class NotifierFactory {
    public static Notifier getNotifier(String type){
        if(type.equals("Email")){
            return new EmailNotifier();
        }else if(type.equals("SMS")){
            return new SMSNotifer();
        }else{
            throw new IllegalArgumentException("Notifier type can be only email or sms");
        }
    }
}
