package abstractfactory;

public class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("Отрисована кнопка в стиле macOS");
    }
}