package LLD.CreationalPatterns.abstractFactory;

public class WindowsButton implements ButtonInterface {
    
    @Override
    public void render(){
        System.out.println("Windows Button");
    }
}
