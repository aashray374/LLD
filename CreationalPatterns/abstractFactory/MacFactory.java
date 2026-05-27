package LLD.CreationalPatterns.abstractFactory;

public class MacFactory implements UIFactory {
    
    @Override
    public ButtonInterface renderButton(){
        return new MacButton();
    }

    @Override 
    public Checkbox renderCheckbox(){
        return new MacCheckbox();
    }
}
