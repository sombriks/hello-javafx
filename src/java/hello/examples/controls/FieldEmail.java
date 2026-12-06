package hello.examples.controls;

import hello.FxmlComponent;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleStringProperty;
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

    private final StringProperty email = new SimpleStringProperty("");

    private final BooleanBinding valid = Bindings.createBooleanBinding(() -> {
        String value = email.get();
        return value != null && value.matches("[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*@[A-Za-z0-9]+(?:[A-Za-z0-9-]*[A-Za-z0-9])?(?:\\.[A-Za-z0-9]+(?:[A-Za-z0-9-]*[A-Za-z0-9])?)+");
    }, email);

    @FXML
    private Label labelEmail;

    @FXML
    private TextField controlEmail;

    public StringProperty emailProperty() {
        return email;
    }

    public BooleanBinding validBinding() {
        return valid;
    }

    @FXML
    private void initialize() {
        labelEmail.setLabelFor(controlEmail);
        controlEmail.textProperty().bindBidirectional(email);
        controlEmail.setTextFormatter(new TextFormatter<String>(change ->
                change.getControlNewText().matches("[A-Za-z0-9.!#$%&'*+/=?^_`{|}~@-]*") ? change : null
        ));
        email.addListener((observable, oldValue, newValue) -> updateValidationStyle());
        updateValidationStyle();
    }

    private void updateValidationStyle() {
        String value = email.get();
        boolean filled = value != null && !value.isEmpty();
        controlEmail.pseudoClassStateChanged(VALID, filled && valid.get());
        controlEmail.pseudoClassStateChanged(INVALID, filled && !valid.get());
    }
}
