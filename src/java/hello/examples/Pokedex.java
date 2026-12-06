package hello.examples;

import hello.FxmlComponent;
import javafx.scene.layout.StackPane;

public class Pokedex extends StackPane implements FxmlComponent {
    public Pokedex() {
        loadTemplate();
    }
}
