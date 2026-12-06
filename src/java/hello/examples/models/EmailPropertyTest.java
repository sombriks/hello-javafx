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
    void bidirectionalBindingShouldBeEnough() {
        EmailProperty email = new EmailProperty();
        StringProperty input = new SimpleStringProperty();
        input.bindBidirectional(email);

        email.set(" a @ v .c ");
        assertEquals("a@v.c", input.get());

        input.set(" b v@a .a ");
        assertEquals("bv@a.a", email.get());
        assertEquals("bv@a.a", input.get());
    }

    @Test
    void oneListenerShouldBeEnough() {
        StringProperty input = new SimpleStringProperty();
        StringProperty input2 = new SimpleStringProperty();
        input.bindBidirectional(input2);
        input.addListener((observable, oldValue, newValue) -> {
            String sanitized = EmailProperty.sanitize(newValue);
            if (!java.util.Objects.equals(newValue, sanitized)) {
                input.set(sanitized);
            }
        });

        input.set(" b v@a .a ");
        assertEquals("bv@a.a", input2.get());
        assertEquals("bv@a.a", input.get());

        input2.set(" b v@ac c .a ");
        assertEquals("bv@acc.a", input.get());
        assertEquals("bv@acc.a", input2.get());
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
    void shouldPropagateListenerSanitizationBackToEveryBoundProperty() {
        StringProperty authority = new SimpleStringProperty();
        StringProperty input = new SimpleStringProperty();
        StringProperty anotherInput = new SimpleStringProperty();
        input.bindBidirectional(authority);
        anotherInput.bindBidirectional(authority);

        authority.addListener((observable, oldValue, newValue) -> {
            String sanitized = EmailProperty.sanitize(newValue);
            if (!java.util.Objects.equals(newValue, sanitized)) {
                authority.set(sanitized);
            }
        });

        input.set("user espa<@example.com");

        assertEquals("userespa@example.com", authority.get());
        assertEquals("userespa@example.com", input.get());
        assertEquals("userespa@example.com", anotherInput.get());
    }
}
