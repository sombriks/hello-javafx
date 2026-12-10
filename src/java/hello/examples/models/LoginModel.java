package hello.examples.models;

import hello.examples.dtos.Login;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.ObjectBinding;

/**
 * 'deep' state on javafx via model definition
 */
public class LoginModel {

    private final EmailProperty email = new EmailProperty();
    private final PasswordProperty password = new PasswordProperty();

    private final BooleanBinding valid = email.validBinding().and(password.validBinding());
    private final ObjectBinding<Login> login = Bindings.createObjectBinding(() -> {
        if (email.isEmpty().or(password.isEmpty()).get()) return null;
        return new Login(email.get(), password.get());
    }, email, password);

    public EmailProperty getEmail() {
        return email;
    }

    public PasswordProperty getPassword() {
        return password;
    }

    public ObjectBinding<Login> getLogin() {
        return login;
    }

    public BooleanBinding validBinding() {
        return valid;
    }

    public void reset() {
        email.set(null);
        password.set(null);
    }
}
