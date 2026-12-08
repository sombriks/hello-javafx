//JAVA 25+
//GAV hello-javafx:hello:0.0.1-SNAPSHOT
//DEPS org.openjfx:javafx-controls:27.0.1.1
//DEPS org.openjfx:javafx-fxml:27.0.1.1
//DEPS com.konghq:unirest-java:3.14.5
//DEPS org.junit.jupiter:junit-jupiter:6.1.3
//DEPS org.junit.platform:junit-platform-console:6.1.3
//DEPS org.testfx:testfx-core:4.0.18
//DEPS org.testfx:testfx-junit5:4.0.18
//SOURCES **/*.java
//FILES ../resources

import hello.App;
import org.junit.platform.console.ConsoleLauncher;

public class Project {

    public static void main(String... args) {
        String mode = "run";
        if (args.length > 0) mode = args[0];
        var resut = switch (mode) {
            case "run" -> {
                App.main();
                yield 0;
            }
            case "test" -> {
                ConsoleLauncher.main("execute", "-p", "hello");
                yield 0;
            }
            default -> {
                IO.println("Unknown mode [%s]".formatted(mode));
                yield 1;
            }
        };
        System.exit(resut);
    }
}
