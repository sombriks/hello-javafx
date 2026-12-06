package hello.examples.controls;

import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(ApplicationExtension.class)
class FieldPasswordTest {
    private FieldPassword field;

    @Start
    private void start(Stage stage) {
        field = new FieldPassword();
        stage.setScene(new Scene(field, 300, 100));
        stage.show();
    }

    @Test
    void shouldShowValidationBackground(FxRobot robot) {
        robot.interact(() -> {
            var input = field.controlPassword;
            field.applyCss();
            var defaultBackground = input.getBackground();

            input.setText("invalid");
            field.applyCss();
            assertEquals(Color.web("#ffebee"), ((LinearGradient) input.getBackground().getFills().getLast().getFill()).getStops().getLast().getColor());

            input.setText("Valid1!");
            field.applyCss();
            assertEquals(Color.web("#e8f5e9"), ((LinearGradient) input.getBackground().getFills().getLast().getFill()).getStops().getLast().getColor());

            input.setText("");
            field.applyCss();
            assertEquals(defaultBackground, input.getBackground());
        });
    }
}
