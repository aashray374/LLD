package LLD.CreationalPatterns.abstractFactory;

public class Main {
    public static void main(String[] args) {
        UIFactory factory = new WindowsFactory();

        ButtonInterface btn = factory.renderButton();
        Checkbox ch = factory.renderCheckbox();

        btn.render();
        ch.render();
    }
}
