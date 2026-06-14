package BehavioralPatterns.chainOfResponsibility;

public abstract class Approver {
    public Approver nextApprover;
    public void setNextApprover(Approver nextApprover){
        this.nextApprover = nextApprover;
    }

    public abstract void handleRequest(int leaveDays); 
}
