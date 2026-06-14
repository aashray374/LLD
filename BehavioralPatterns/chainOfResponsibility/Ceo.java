package BehavioralPatterns.chainOfResponsibility;

public class Ceo extends Approver {
    @Override
    public void handleRequest(int leaveDays){
        if(leaveDays<=20){
            System.out.println("Leave Granted by CEO");
        }else if (nextApprover != null) { 
            nextApprover.handleRequest(leaveDays);
        } else {
            System.out.println("Leave request denied. Too many days!");
        }
    }
}
