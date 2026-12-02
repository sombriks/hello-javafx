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

## Noteworthy

- The `main` in [App](src/java/hello/App.java) is a lie, use _any_ other main 
  function to call that one unless you want to do manual module path 
  configuration.
- On custom components with associated `fxml` templates, the use of `fx:root` 
  specifying the `type` as the component class is a good practice and IDEs will 
  use the hint to navigate between template and the Java code.
- [SceneBuilder][scene-builder] helps and comes bundled with intellij.

[scene-builder]: https://gluonhq.com/products/scene-builder/
