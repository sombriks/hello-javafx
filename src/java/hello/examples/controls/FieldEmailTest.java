package hello.examples.controls;

import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import hello.examples.models.EmailProperty;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(ApplicationExtension.class)
class FieldEmailTest {
    private FieldEmail field;

    @Start
    private void start(Stage stage) {
        field = new FieldEmail();
        stage.setScene(new Scene(field, 300, 100));
        stage.show();
    }

    @Test
    void shouldSanitizeIllegalCharactersDirectly() {
        EmailProperty email = new EmailProperty();

        assertFalse(email.validBinding().get());
        email.set("user espa<@example.com");

        assertEquals("userespa@example.com", email.get());
        assertTrue(email.validBinding().get());

        email.set("user@");
        assertFalse(email.validBinding().get());
    }

    @Test
    void shouldShowValidationBackground(FxRobot robot) {
        robot.interact(() -> {
            TextField input = (TextField) field.lookup("#controlEmail");
            field.applyCss();
            var defaultBackground = input.getBackground();

            input.setText("invalid");
            field.applyCss();
            assertEquals(Color.web("#ffebee"), ((LinearGradient) input.getBackground().getFills().getLast().getFill()).getStops().getLast().getColor());

            input.setText("user@example.com");
            field.applyCss();
            assertEquals(Color.web("#e8f5e9"), ((LinearGradient) input.getBackground().getFills().getLast().getFill()).getStops().getLast().getColor());

            input.setText("");
            field.applyCss();
            assertEquals(defaultBackground, input.getBackground());
            assertNotEquals(Color.web("#e8f5e9"), input.getBackground().getFills().getLast().getFill());
        });
    }

    @Test
    void shouldPropagateSanitizedTextThroughBinding(FxRobot robot) {
        robot.interact(() -> {
            TextField input = (TextField) field.lookup("#controlEmail");

            input.setText("user espa<@example.com");

            assertEquals("userespa@example.com", field.emailProperty().get());
            assertEquals("userespa@example.com", input.getText());
        });
    }
}
