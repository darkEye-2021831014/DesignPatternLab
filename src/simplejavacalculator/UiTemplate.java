package Simple-Java-Calculator-master.src.simplejavacalculator;

abstract class UiTemplate {
    final void render() {
        setupLayout();
        addComponents();
        show();
    }

    abstract void show();
}

class CalculatorUI extends UiTemplate {
    @Override
    void setupLayout() {
        System.out.println("Setting up calculator layout...");
    }

    @Override
    void addComponents() {
        System.out.println("Adding buttons and display to calculator...");
    }

    @Override
    void show() {
        System.out.println("Displaying the calculator UI.");
    }
}

class fontMain implements UiTemplate {
    @Override
    void setupLayout() {
        System.out.println("Setting up font selection layout...");
    }

    @Override
    void addComponents() {
        System.out.println("Adding font options to the UI...");
    }

    @Override
    void show() {
        System.out.println("Displaying the font selection UI.");
    }
}

class Main {
    public static void main(String[] args) {
        UiTemplate calculatorUI = new CalculatorUI();
        calculatorUI.render();
    }
}