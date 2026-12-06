# [Hello (reactive)  JavaFX][repp]

[repp]: https://github.com/sombriks/hello-javafx

Personal cookbook, random experiments, anything about JavaFX and the correct 
way to work with it.

Also exploring the ways of [reactive UIs][reactivity]

[reactivity]: https://sombriks.com.br/blog/0103-ten-reacrtive-design-patterns/

## Requirements

This project has [jbang wrapper][jbwrapper], it provisions everything anywhere.

[jbwrapper]: https://www.jbang.dev/documentation/jbang/latest/cli/jbang-wrapper.html

## How to run 

```bash
./jbang runApp@.
```

## How to test

```bash
./jbang testApp@.
```

On Linux, run the tests without a display or physical mouse using JavaFX's
native headless platform (JavaFX 26 or newer):

```bash
env -u DISPLAY JBANG_APP_JAVA_OPTIONS='-Dglass.platform=Headless -Dtestfx.robot=glass' ./jbang testApp@.
```

## Noteworthy

- The `main` in [App](src/java/hello/App.java) is a lie, use _any_ other main 
  function to call that one unless you want to do manual module path 
  configuration.
- On custom components with associated `fxml` templates, the use of `fx:root` 
  specifying the `type` as the component class is a good practice and IDEs will 
  use the hint to navigate between template and the Java code.
- [SceneBuilder][scene-builder] helps and comes bundled with intellij.
- Deep reactivity is tricky, not because it's hard, but because the _model_ 
  approach is too flexible. Just create a pojo containing all the reactive 
  properties and pojos within projso and that's it.
- `feedbackBinding` lets a property send its normalized value back to a bound
  property, keeping connected reactive state consistent.
- [TestFX][TestFX] looks like magic. It requires neither _Monocle_ nor _Xvfb_. 
  Other operating systems have not been verified. TestFX may print JavaFX 
  module-access exceptions during setup and cleanup, and Java may warn about 
  native access, but it works. Check the JUnit report for the test results.
- A `DebouncedProperty` implements yet another popylar reactive design pattern. 
  For JavaFX though, it's important to override the bind/unbind methods so 
  unidirectional bindings behave as expected.

[scene-builder]: https://gluonhq.com/products/scene-builder/
[TestFX]: https://github.com/TestFX/TestFX
