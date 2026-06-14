package BehavioralPatterns.chainOfResponsibility;

public class Main {

    public static void main(String[] args){
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver ceo = new Ceo();

        supervisor.setNextApprover(manager);
        manager.setNextApprover(ceo);

        int request = 12;
        supervisor.handleRequest(request);
    }
    
}
