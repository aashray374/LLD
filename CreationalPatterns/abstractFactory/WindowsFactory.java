package LLD.CreationalPatterns.abstractFactory;


public class WindowsFactory implements UIFactory {
    
    @Override
    public ButtonInterface renderButton(){
        return new WindowsButton();
    }

    @Override 
    public Checkbox renderCheckbox(){
        return new WindowsCheckbox();
    }
}
