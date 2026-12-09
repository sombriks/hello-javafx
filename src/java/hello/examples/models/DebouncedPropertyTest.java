package hello.examples.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(ApplicationExtension.class)
class DebouncedPropertyTest {

    @Start
    private void start(Stage stage) {
        stage.setScene(new Scene(new javafx.scene.layout.StackPane(), 100, 100));
        stage.show();
    }

    @Test
    void shouldDiscardRapidChangesAndCommitOnlyTheLatestAfterDelay(FxRobot robot) throws InterruptedException {
        DebouncedStringProperty property = new DebouncedStringProperty(250);
        List<String> observedValues = new ArrayList<>();

        robot.interact(() -> {
            property.addListener((observable, oldValue, newValue) -> observedValues.add(newValue));
            property.set("first");
        });

        Thread.sleep(125);
        robot.interact(() -> property.setValue("latest"));
        Thread.sleep(175);

        robot.interact(() -> {
            assertNull(property.get());
            assertEquals(List.of(), observedValues);
        });

        Thread.sleep(150);
        robot.interact(() -> {
            assertEquals("latest", property.get());
            assertEquals(List.of("latest"), observedValues);
        });
    }

    @Test
    void shouldDebounceValuesFromBoundStringProperty(FxRobot robot) throws InterruptedException {
        DebouncedStringProperty debounced = new DebouncedStringProperty(250);
        SimpleStringProperty source = new SimpleStringProperty();
        List<String> sourceValues = new ArrayList<>();
        List<String> debouncedValues = new ArrayList<>();

        robot.interact(() -> {
            source.addListener((observable, oldValue, newValue) -> sourceValues.add(newValue));
            debounced.addListener((observable, oldValue, newValue) -> debouncedValues.add(newValue));
            source.bindBidirectional(debounced);

            source.set("first");
            source.set("second");
            source.set("latest");

            assertEquals(List.of("first", "second", "latest"), sourceValues);
        });

        Thread.sleep(100);
        robot.interact(() -> {
            assertEquals(List.of("first", "second", "latest"), sourceValues);
            assertEquals(List.of(), debouncedValues);
        });

        Thread.sleep(250);
        robot.interact(() -> {
            assertEquals("latest", debounced.get());
            assertEquals(List.of("latest"), debouncedValues);
        });
    }

    @Test
    void shouldDelayUnidirectionalBindingValues(FxRobot robot) throws InterruptedException {
        DebouncedStringProperty debounced = new DebouncedStringProperty(250);
        SimpleStringProperty source = new SimpleStringProperty();

        robot.interact(() -> {
            debounced.bind(source);
            assertTrue(debounced.isBound());
            source.set("latest");
            assertNull(debounced.get());
        });

        Thread.sleep(150);
        robot.interact(() -> assertNull(debounced.get()));

        Thread.sleep(150);
        robot.interact(() -> assertEquals("latest", debounced.get()));
    }
}
