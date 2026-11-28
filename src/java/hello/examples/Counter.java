package hello.examples;

import hello.FxmlComponent;
import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

/**
 * simplest one, event ingress and atomic state
 */
public class Counter extends StackPane implements FxmlComponent {

    public Counter() {
        loadTemplate();
    }

    private final IntegerProperty count = new SimpleIntegerProperty(0);

    @FXML
    private Button btn;

    @FXML
    private void increment() {
        count.set(count.get() + 1);
    }

    @FXML
    private void initialize() {
        btn.textProperty().bind(Bindings.concat("Counter: ", count));
    }
}
