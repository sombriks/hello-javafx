package hello.examples.controls;

import hello.FxmlComponent;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleStringProperty;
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

    private final StringProperty password = new SimpleStringProperty();

    private final BooleanBinding valid = Bindings.createBooleanBinding(() -> {
        String value = password.get();
        return value != null && value.matches("(?=.{6,}$)(?=.*[A-Z])(?=.*[0-9])(?=.*[^A-Za-z0-9\\s]).*");
    }, password);


    @FXML
    private Label labelPassword;

    @FXML
    public PasswordField controlPassword;

    public StringProperty passwordProperty() {
        return password;
    }

    public BooleanBinding validBinding() {
        return valid;
    }

    @FXML
    private void initialize() {
        labelPassword.setLabelFor(controlPassword);
        controlPassword.textProperty().bindBidirectional(password);
        password.addListener((observable, oldValue, newValue) -> updateValidationStyle());
        updateValidationStyle();
    }

    private void updateValidationStyle() {
        String value = password.get();
        boolean filled = value != null && !value.isEmpty();
        controlPassword.pseudoClassStateChanged(VALID, filled && valid.get());
        controlPassword.pseudoClassStateChanged(INVALID, filled && !valid.get());
    }
}
