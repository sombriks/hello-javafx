package hello.examples.controls;

import hello.FxmlComponent;
import hello.examples.models.PasswordProperty;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.StackPane;

public class FieldPassword extends StackPane implements FxmlComponent {
    private static final PseudoClass VALID = PseudoClass.getPseudoClass("valid");
    private static final PseudoClass INVALID = PseudoClass.getPseudoClass("invalid");
    public FieldPassword() {
        loadTemplate();
    }

    private final PasswordProperty password = new PasswordProperty();

    @FXML
    private Label labelPassword;

    @FXML
    public PasswordField controlPassword;

    public StringProperty passwordProperty() {
        return password;
    }

    public BooleanBinding validBinding() {
        return password.validBinding();
    }

    @FXML
    private void initialize() {
        labelPassword.setLabelFor(controlPassword);
        password.feedbackBinding(controlPassword.textProperty());
        password.addListener((observable, oldValue, newValue) -> updateValidationStyle());
        updateValidationStyle();
    }

    private void updateValidationStyle() {
        String value = password.get();
        boolean filled = value != null && !value.isEmpty();
        boolean isValid = password.validBinding().get();
        controlPassword.pseudoClassStateChanged(VALID, filled && isValid);
        controlPassword.pseudoClassStateChanged(INVALID, filled && !isValid);
    }
}
