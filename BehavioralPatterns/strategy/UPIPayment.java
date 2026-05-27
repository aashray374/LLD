package LLD.BehavioralPatterns.strategy;

public class UPIPayment implements PaymentStrategy {

    @Override
    public void pay(){
        System.out.println("Payment via UPI");
    }
    
}
