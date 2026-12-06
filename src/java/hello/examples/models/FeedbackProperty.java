package hello.examples.models;

import javafx.beans.property.Property;
import javafx.beans.property.StringProperty;

import java.util.Objects;

public interface FeedbackProperty extends Property<String> {

    default void feedbackBinding(StringProperty target) {
        bindBidirectional(target);
        addListener((observable, oldValue, newValue) -> {
            if (!Objects.equals(target.get(), newValue)) {
                target.set(newValue);
            }
        });
    }
}
