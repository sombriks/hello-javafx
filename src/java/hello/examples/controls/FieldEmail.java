package hello.examples.controls;

import hello.FxmlComponent;
import hello.examples.models.EmailProperty;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.StackPane;

public class FieldEmail extends StackPane implements FxmlComponent {
    private static final PseudoClass VALID = PseudoClass.getPseudoClass("valid");
    private static final PseudoClass INVALID = PseudoClass.getPseudoClass("invalid");
    public FieldEmail() {
        loadTemplate();
    }

    private final EmailProperty email = new EmailProperty();

    @FXML
    private Label labelEmail;

    @FXML
    private TextField controlEmail;

    public StringProperty emailProperty() {
        return email;
    }

    public BooleanBinding validBinding() {
        return email.validBinding();
    }

    @FXML
    private void initialize() {
        labelEmail.setLabelFor(controlEmail);
        controlEmail.textProperty().bindBidirectional(email);
        controlEmail.textProperty().addListener((observable, oldValue, newValue) -> {
            String sanitized = EmailProperty.sanitize(newValue);
            if (!java.util.Objects.equals(sanitized, newValue)) {
                controlEmail.setText(sanitized);
            }
        });
        email.addListener((observable, oldValue, newValue) -> updateValidationStyle());
        updateValidationStyle();
    }

    private void updateValidationStyle() {
        String value = email.get();
        boolean filled = value != null && !value.isEmpty();
        boolean isValid = email.validBinding().get();
        controlEmail.pseudoClassStateChanged(VALID, filled && isValid);
        controlEmail.pseudoClassStateChanged(INVALID, filled && !isValid);
    }
}
