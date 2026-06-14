package BehavioralPatterns.chainOfResponsibility;

public class Supervisor extends Approver {
    @Override
    public void handleRequest(int leaveDays){
        if(leaveDays<=3){
            System.out.println("Leave Granted by supervisor");
        }else if (nextApprover != null) { // Pass on if not handled
            nextApprover.handleRequest(leaveDays);
        } else {
            System.out.println("Leave request denied. Too many days!");
        }
    }
}
