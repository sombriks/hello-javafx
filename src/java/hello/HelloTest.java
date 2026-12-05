package hello;

import hello.examples.Counter;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.control.LabeledMatchers.hasText;

@ExtendWith(ApplicationExtension.class)
class HelloTest {

    Counter counter;

    @Start
    private void start(Stage stage) {
        counter = new Counter();
        stage.setScene(new Scene(counter, 300, 200));
        stage.show();
    }

    @Test
    void shouldIncrement(FxRobot robot) {
        verifyThat("#btn", hasText("Counter: 0"));
        robot.clickOn("#btn");
        WaitForAsyncUtils.waitForFxEvents();
        verifyThat("#btn", hasText("Counter: 1"));
    }
}
