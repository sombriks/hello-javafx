package hello.examples;

import hello.FxmlComponent;
import hello.examples.controls.FieldEmail;
import hello.examples.controls.FieldPassword;
import hello.examples.dtos.Login;
import hello.examples.models.LoginModel;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

/**
 * deep state sample. Do it with property models
 */
public class LoginForm extends StackPane implements FxmlComponent {

    public LoginForm() {
        loadTemplate();
    }

    private final LoginModel model = new LoginModel();

    @FXML
    private FieldEmail fieldEmail;

    @FXML
    private FieldPassword fieldPassword;

    @FXML
    private Button bLogin;

    @FXML
    private void cancel() {
        model.reset();
    }

    @FXML
    private void login() {
        Login login = model.getLogin().get();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Login");
        alert.setHeaderText("Login successful!");
        alert.setContentText(login.toString());
        alert.showAndWait();
        model.reset();
    }

    @FXML
    private void initialize() {
        fieldEmail.emailProperty().bindBidirectional(model.getEmail());
        fieldPassword.passwordProperty().bindBidirectional(model.getPassword());
        bLogin.disableProperty().bind(model.getValid()
                .and(fieldEmail.validBinding())
                .and(fieldPassword.validBinding())
                .not());
    }

}
