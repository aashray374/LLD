package LLD.BehavioralPatterns.strategy;

public class NETBankingPayment implements PaymentStrategy {
    
    @Override
    public void pay(){
        System.out.println("Payment via NET Banking");
    }
}
