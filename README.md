# [Hello (Reactive) JavaFX][repp]

[repp]: https://github.com/sombriks/hello-javafx

A personal cookbook of random experiments and examples of JavaFX, with a focus
on working with it correctly.

It also explores approaches to [reactive UIs][reactivity].

[reactivity]: https://sombriks.com.br/blog/0103-ten-reactive-design-patterns/

## Requirements

This project uses the [JBang wrapper][jbwrapper], which provisions everything
needed to run it anywhere.

[jbwrapper]: https://www.jbang.dev/documentation/jbang/latest/cli/jbang-wrapper.html

## How to run

```bash
./jbang runApp@.
```

## How to test

```bash
./jbang testApp@.
```

On Linux, run the tests without a display or a physical mouse using JavaFX's
native headless platform (JavaFX 26 or newer):

```bash
env -u DISPLAY JBANG_APP_JAVA_OPTIONS='-Dglass.platform=Headless -Dtestfx.robot=glass' ./jbang testApp@.
```

## Noteworthy

- Use `./jbang idealize@sombriks/idealize -f src/java/{roject.java` to 
  regenerate IntelliJ config files. The [idealize][idealize] project is still a 
  work in progress.
- The `main` method in [App](src/java/hello/App.java) is a lie. Use any other 
  main method to call it unless you want to configure the module path manually.
- For custom components with an associated FXML template, using `fx:root` and
  specifying the component class as `type` is a good practice. IDEs can use
  this hint to navigate between the template and the Java code.
- [Scene Builder][scene-builder] is useful and comes bundled with IntelliJ IDEA.
- Deep reactivity is tricky, not because it is difficult, but because the
  _model_ approach is too much flexible. Simply create a POJO containing all the
  reactive properties and nested POJOs, and that is it.
- `feedbackBinding` lets a property send its normalized value back to a bound
  property, keeping connected reactive state consistent.
- [TestFX][TestFX] looks like magic. It requires neither _Monocle_ nor _Xvfb_.
  Other operating systems have not been verified. TestFX may print JavaFX
  module-access exceptions during setup and cleanup, and Java may warn about 
  native access, but it works. Check the JUnit report for the test results.
- A `DebouncedProperty` implements another popular reactive design pattern.
  For JavaFX, though, it is important to override the bind/unbind methods so
  unidirectional bindings behave as expected. As a side note, `PauseTransition`
  from the animations package is a useful primitive for implementing this
  behavior without threads or executors.
- Remote reactive state is handled by `Service`. This primitive is similar to
  implementations on other platforms: it exposes state for the result, errors,
  and loading status. It becomes especially reusable when local properties
  debounce a new remote query before the service starts.

[idealize]: https://github.com/sombriks/idealize
[scene-builder]: https://gluonhq.com/products/scene-builder/
[TestFX]: https://github.com/TestFX/TestFX

## Reactive state vs. state machines

One question arose during this exploration: is all of this just a poorly
designed state machine?

The short answer is no.

State-based reactivity can be used to assemble state machines, but state graphs
and state machines have different concerns.

State machines prioritize transitions between states and the invariants that
determine whether a transition is valid. Their states describe mutually
exclusive modes of the machine.

Reactive state graphs can represent orthogonal states, several event input
points, and multiple side effects at once. Their primary concerns are state
propagation and derivation.

A state machine asks: "Is this transition valid given the current invariants?"
A state graph asks: "What derived state follows from this input?"

So, state machines and state-based reactivity are two distinct beasts.
