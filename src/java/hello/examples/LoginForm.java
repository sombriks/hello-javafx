package hello.examples;

import hello.FxmlComponent;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;

/**
 * deep state
 */
public class LoginForm extends StackPane implements FxmlComponent {

    public LoginForm() {
        loadTemplate();
    }

    @FXML
    private void cancel() {}

    @FXML
    private void login() {}
}
