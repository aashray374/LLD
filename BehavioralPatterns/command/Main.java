package BehavioralPatterns.command;

public class Main {
    
    public static void main(String[] args){
        Receiver receiver = new Receiver();

        Command onCommand = new TurnOnCommand(receiver);
        Command offCommand = new TurnOffCommand(receiver);
        Invoker invoker = new Invoker();

        invoker.setOffCommand(offCommand);
        invoker.setOnCommand(onCommand);

        invoker.pressOffButton();
        invoker.pressOnButton();
    }
}
