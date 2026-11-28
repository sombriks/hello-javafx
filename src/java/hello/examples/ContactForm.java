package hello.examples;

import hello.FxmlComponent;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import jdk.internal.joptsimple.internal.Strings;

record Contact(String name, String address) {
}

/**
 * deep state, event ingress and derived state
 */
public class ContactForm extends StackPane implements FxmlComponent {
    public ContactForm() {
        loadTemplate();
    }

    // atomic states
    private final StringProperty nameProperty = new SimpleStringProperty("");
    private final StringProperty addressProperty = new SimpleStringProperty("");
    // 'deep' state
    private final ObjectProperty<Contact> contact = new SimpleObjectProperty<>();
    // derived states. this is so cool
    private final BooleanBinding validContact = contact.isNotNull();
    private final BooleanBinding validName = nameProperty.isNotEmpty();
    private final BooleanBinding validAddress = addressProperty.isNotEmpty();
    private final ObjectBinding<Contact> updatedContact = Bindings.createObjectBinding(() -> {
        if (Strings.isNullOrEmpty(nameProperty.get()) || Strings.isNullOrEmpty(addressProperty.get())) {
            return null;
        }
        return new Contact(nameProperty.get(), addressProperty.get());
    }, nameProperty, addressProperty);

    @FXML
    private TextField nameControl;

    @FXML
    private TextArea addressControl;

    @FXML
    private Button bSave;

    @FXML
    private void cancel() {
        contact.set(null);
    }

    @FXML
    private void save() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Contact saved");
        alert.setHeaderText("Contact saved successfully.");
        alert.setContentText(contact.get().toString());
        alert.showAndWait();
        // cleanup
        cancel();
    }

    @FXML
    private void initialize() {
        // 2-way bindings
        nameControl.textProperty().bindBidirectional(nameProperty);
        addressControl.textProperty().bindBidirectional(addressProperty);
        // validations
        bSave.disableProperty().bind(validContact.and(validName).and(validAddress).not());
        // side effects. can be promoted to private methods to promote a cleaner setup
        contact.addListener((obs, oldContact, newContact) -> {
            if (newContact != null) {
                nameProperty.set(newContact.name());
                addressProperty.set(newContact.address());
            } else {
                nameProperty.set("");
                addressProperty.set("");
            }
        });
        updatedContact.addListener((obs, oldContact, newContact) -> {
            if (newContact != null && !newContact.equals(contact.get())) {
                contact.set(newContact);
            }
        });
    }
}
