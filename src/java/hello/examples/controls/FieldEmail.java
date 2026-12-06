package hello.examples.controls;

import hello.FxmlComponent;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.StackPane;

public class FieldEmail extends StackPane implements FxmlComponent {
    public FieldEmail() {
        loadTemplate();
    }

    private final StringProperty email = new SimpleStringProperty("");

    @FXML
    private Label labelEmail;

    @FXML
    private TextField controlEmail;

    public StringProperty getEmail() {
        return email;
    }

    @FXML
    private void initialize() {
        labelEmail.setLabelFor(controlEmail);
        controlEmail.textProperty().bindBidirectional(email);
        controlEmail.setTextFormatter(new TextFormatter<String>(change ->
                change.getControlNewText().matches("[A-Za-z0-9.!#$%&'*+/=?^_`{|}~@-]*") ? change : null
        ));
    }
}
