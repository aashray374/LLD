package BehavioralPatterns.chainOfResponsibility;

public class Manager extends Approver {
    @Override
    public void handleRequest(int leaveDays){
        if(leaveDays<=10){
            System.out.println("Leave Granted by manager");
        }else if (nextApprover != null) { // Pass on if not handled
            nextApprover.handleRequest(leaveDays);
        } else {
            System.out.println("Leave request denied. Too many days!");
        }
    }
}
