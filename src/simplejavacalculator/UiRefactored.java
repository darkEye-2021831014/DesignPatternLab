package simplejavacalculator;

import java.util.ArrayList;
import java.util.List;

interface PanelBox {
    void show();
}

class Panel implements PanelBox {
    private List<PanelBox> children = new ArrayList<>();

    public void add(PanelBox panelBox) {
        children.add(panelBox);
    }

    public void show() {
        for (PanelBox panelBox : children) {
            panelBox.show();
        }
    }
}

class Button implements PanelBox {
    private String name;

    public Button(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("Button: " + name);
    }
}

public class UiRefactored {
    public static void main(String[] args) {
        Panel mainPanel = new Panel();

        Panel topPanel = new Panel();
        topPanel.add(new Button("7"));
        topPanel.add(new Button("8"));
        topPanel.add(new Button("9"));
        topPanel.add(new Button("/"));

        Panel middlePanel = new Panel();
        middlePanel.add(new Button("4"));
        middlePanel.add(new Button("5"));
        middlePanel.add(new Button("6"));
        middlePanel.add(new Button("*"));

        Panel bottomPanel = new Panel();
        bottomPanel.add(new Button("1"));
        bottomPanel.add(new Button("2"));
        bottomPanel.add(new Button("3"));
        bottomPanel.add(new Button("-"));

        mainPanel.add(topPanel);
        mainPanel.add(middlePanel);
        mainPanel.add(bottomPanel);
        mainPanel.add(new Button("0"));
        mainPanel.add(new Button("+"));
        mainPanel.add(new Button("="));

        mainPanel.show();
    }
}