package simplejavacalculator;

interface state {
    void writer();
}

class butDevide implements state {
    public void writer() {
        System.out.println("You have pressed Divide Button");
    }
}

class butMultiply implements state {
    public void writer() {
        System.out.println("You have pressed Multiply Button");
    }
}

class butAdd implements state {
    public void writer() {
        System.out.println("You have pressed Add Button");
    }
}

class butSubtract implements state {
    public void writer() {
        System.out.println("You have pressed Subtract Button");
    }
}

class butSquare implements state {
    public void writer() {
        System.out.println("You have pressed Square Button");
    }
}

// and so on for other buttons

class UIStateRefactored {
    private state currentState;

    public void setState(state state) {
        this.currentState = state;
    }

    public void pressButton() {
        currentState.writer();
    }

    public static void main(String[] args) {
        UIStateRefactored ui = new UIStateRefactored();

        ui.setState(new butAdd());
        ui.pressButton();

        ui.setState(new butSubtract());
        ui.pressButton();

        ui.setState(new butMultiply());
        ui.pressButton();

        ui.setState(new butDevide());
        ui.pressButton();

        ui.setState(new butSquare());
        ui.pressButton();
    }
}

// this is an example where we can easily switch between states using state
// pattern