package hello;

import hello.examples.ContactForm;
import hello.examples.Counter;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

@ExtendWith(ApplicationExtension.class)
class HelloTest {

    Counter counter;
    ContactForm contactForm;

    @Start
    private void start(Stage stage) {
        counter = new Counter();
        contactForm = new ContactForm();
        stage.setScene(new Scene(new VBox(counter, contactForm), 300, 200));
        stage.show();
    }

    @Test
    void shouldIncrement(FxRobot robot) {
        verifyThat("#btn", hasText("Counter: 0"));
        robot.clickOn("#btn");
        WaitForAsyncUtils.waitForFxEvents();
        verifyThat("#btn", hasText("Counter: 1"));
    }

    @Test
    void shouldEnableSave(FxRobot robot) {
        Button save = robot.lookup("#bSave").queryButton();
        assertTrue(save.isDisabled());

        TextField nameControl = robot.lookup("#nameControl").queryAs(TextField.class);
        robot.clickOn("#nameControl");
        WaitForAsyncUtils.waitForFxEvents();
        nameControl.setText("Alice");
        assertTrue(save.isDisabled());

        TextArea addressControl = robot.lookup("#addressControl").queryAs(TextArea.class);
        robot.clickOn("#addressControl");
        WaitForAsyncUtils.waitForFxEvents();
        addressControl.setText("My address");

        assertFalse(save.isDisabled());
    }
}
