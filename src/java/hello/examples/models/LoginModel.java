package hello.examples.models;

import hello.examples.dtos.Login;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * deep state on javafx: model definition
 */
public class LoginModel {

    private final StringProperty email = new SimpleStringProperty();
    private final StringProperty password = new SimpleStringProperty();

    private final BooleanBinding valid = email.isNotEmpty().and(password.isNotEmpty());
    private final ObjectBinding<Login> login = Bindings.createObjectBinding(() -> {
        if (email.isEmpty().or(password.isEmpty()).get()) return null;
        return new Login(email.get(), password.get());
    }, email, password);

    public LoginModel() {
//        validLogin.
    }

    public StringProperty getEmail() {
        return email;
    }

    public StringProperty getPassword() {
        return password;
    }

    public ObjectBinding<Login> getLogin() {
        return login;
    }

    public BooleanBinding getValid() {
        return valid;
    }

    public void reset() {
        email.set(null);
        password.set(null);
    }
}
