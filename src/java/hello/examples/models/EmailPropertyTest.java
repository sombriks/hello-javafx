package hello.examples.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmailPropertyTest {

    @Test
    void shouldSanitizeDirectValuesAndUpdateValidityBinding() {
        EmailProperty email = new EmailProperty();

        assertFalse(email.validBinding().get());

        email.set("user espa<@example.com ");
        assertEquals("userespa@example.com", email.get());
        assertTrue(email.validBinding().get());

        email.set("user@");
        assertFalse(email.validBinding().get());
    }

    @Test
    void shouldPropagateSanitizedValueWhenInputSanitizesItsChange() {
        EmailProperty email = new EmailProperty();
        StringProperty input = new SimpleStringProperty();
        input.bindBidirectional(email);
        input.addListener((observable, oldValue, newValue) -> {
            String sanitized = EmailProperty.sanitize(newValue);
            if (!java.util.Objects.equals(newValue, sanitized)) {
                input.set(sanitized);
            }
        });

        input.set("user espa<@example.com");

        assertEquals("userespa@example.com", input.get());
        assertEquals("userespa@example.com", email.get());
        assertTrue(email.validBinding().get());
    }

    @Test
    void shouldObserveSourceOfThruth() {
        EmailProperty email = new EmailProperty();
        StringProperty input = new SimpleStringProperty();
        input.bindBidirectional(email);
        email.addListener((observable, oldValue, newValue) -> {
            if (!java.util.Objects.equals(newValue, oldValue)) {
                input.set(newValue);
            }
        });

        input.set("user espa<@example .com ");

        assertEquals("userespa@example.com", input.get());
        assertEquals("userespa@example.com", email.get());
        assertTrue(email.validBinding().get());
    }

    @Test
    void shouldDoFeedbackBinding() {
        EmailProperty email = new EmailProperty();
        StringProperty input = new SimpleStringProperty();
        email.feedbackBinding(input);

        input.set("user espa<@example .com ");
        assertEquals("userespa@example.com", input.get());
        assertEquals("userespa@example.com", email.get());
        assertTrue(email.validBinding().get());

        email.set("a. user espa<@example .com ");
        assertEquals("a.userespa@example.com", input.get());
        assertEquals("a.userespa@example.com", email.get());
        assertTrue(email.validBinding().get());
    }
}
