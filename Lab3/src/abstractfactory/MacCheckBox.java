package abstractfactory;

public class MacCheckBox implements CheckBox{
    @Override
    public void paint() {
        System.out.println("Отрисован чекбокс в стиле macOS");
    }
}