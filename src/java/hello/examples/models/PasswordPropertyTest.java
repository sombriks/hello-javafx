package hello.examples.models;

import javafx.beans.property.SimpleStringProperty;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordPropertyTest {

    @Test
    void shouldSanitizeSetAndSetValueAndUpdateValidity() {
        PasswordProperty password = new PasswordProperty();

        assertFalse(password.validBinding().get());

        password.set("Valid\u00001!");
        assertEquals("Valid1!", password.get());
        assertTrue(password.validBinding().get());

        password.setValue("invalid");
        assertFalse(password.validBinding().get());
    }

    @Test
    void shouldFeedBackSanitizedValueToBoundProperty() {
        PasswordProperty password = new PasswordProperty();
        SimpleStringProperty input = new SimpleStringProperty();

        password.feedbackBinding(input);
        input.set("Valid\u00001!");

        assertEquals("Valid1!", password.get());
        assertEquals("Valid1!", input.get());

        password.set("New\u00002!");
        assertEquals("New2!", input.get());
    }
}
