package LLD.BehavioralPatterns.strategy;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        PaymentStrategy upiStrategy = new UPIPayment();
        PaymentStrategy netBankingStrategy = new NETBankingPayment();

        paymentService.setStrategy(netBankingStrategy);
        paymentService.pay();

        paymentService.setStrategy(upiStrategy);
        paymentService.pay();
    }
}
