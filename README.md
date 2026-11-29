# JavaFX Login Demo

This repository follows the classroom build of a small JavaFX application. Each `step-N` branch is a snapshot after one teaching step. `step-11` is the stopping point for the independent dashboard task. `step-12` shows dashboard navigation; `step-13` and `main` also include sign out. The code and file names are English. Text shown in the login application is Bosnian; the initial Hello screen is IntelliJ's generated example.

Use JDK 25, Maven, JavaFX 25.0.3 after Step 4, FXML, Scene Builder, and an external CSS file. The project uses fixed demo credentials `admin` / `admin`; there is no database or real authentication service.

## Open and run

Open this directory in IntelliJ IDEA as a Maven project and select JDK 25. The Maven wrapper is included. After a POM change, use **Maven → Reload All Maven Projects**. In a terminal, run `./mvnw javafx:run` on macOS/Linux or `mvnw.cmd javafx:run` on Windows. In IntelliJ, run `ba.unze.demo.Launcher` as an Application. Run the compiler with `./mvnw -q -DskipTests compile`.

Use `git switch step-5` to inspect a snapshot and `git switch main` to return to the completed app. Create your own branch before changing a teaching snapshot, for example `git switch -c exercise/my-dashboard step-11`.

The `step-1` snapshot intentionally preserves the Java 8 compiler setting from the generator and does not compile with `module-info.java`. Apply Step 2 or switch to `step-2` before running. The remaining numbered snapshots compile. `target/` contains generated build output and should not be edited.

## MVC and ownership

The **View** is FXML: it describes controls, text, and layout. The **Controller** responds to user actions and updates labels. The **Model** owns the demo credential check and the current username. `LoginApplication` owns the window (`Stage`) and creates a single `LoginModel` for that application instance. `FXMLLoader.load()` creates the view and its controller; `getController()` works only after `load()`. The application passes the same model object to each controller. This is dependency passing, not a global Singleton.

`pom.xml` is Maven configuration, similar in purpose to Node's `package.json`. `module-info.java` declares Java module access; it does not download dependencies. Maven Group and Artifact in this project are `ba.unze` and `demo`, analogous in a limited way to an npm scope and package name. `mvnw` and `mvnw.cmd` run the project's Maven wrapper on Unix-like systems and Windows.

## Step 1: Create the Maven JavaFX project

In IntelliJ's JavaFX project wizard choose Java, Maven, and JDK 25. Set Group to `ba.unze` and Artifact to `demo`. Do not select additional libraries. The generator creates a Hello window, `pom.xml`, `module-info.java`, source files, resources, and a Maven wrapper. This snapshot retains the generated Java 8 compiler source and target values so the first run shows the compatibility problem discussed in Step 2.

Read `pom.xml` from top to bottom: `modelVersion` selects the POM format; `groupId`, `artifactId`, and `version` identify this project as `ba.unze:demo:1.0-SNAPSHOT`; `dependencies` lists the libraries Maven downloads; `build/plugins` configures compilation and JavaFX execution. JUnit dependencies have `test` scope and are not part of the login interface. In `module-info.java`, `requires` declares JavaFX modules, `opens` permits FXML injection into private members, and `exports` exposes the public application package.

## Step 2: Fix Java compilation and run

Replace `<source>8</source>` and `<target>8</target>` with `<release>25</release>` in the Maven compiler plugin. Java modules require Java 9 or later, so a project with `module-info.java` cannot compile as Java 8 source. Reload Maven. `Launcher.main` starts JavaFX; JavaFX calls `HelloApplication.start(Stage)`, which loads `hello-view.fxml`, puts it in a `Scene`, sets the scene on the `Stage`, and shows the window. Click **Hello!** to check the event.

## Step 3: Read the generated files

- `pom.xml`: `groupId`, `artifactId`, and `version` identify the Maven artifact. `dependencies` list JavaFX controls and FXML plus test-scoped JUnit. The compiler plugin sets Java release 25; the JavaFX plugin names the entry class.
- `module-info.java`: `requires` names JavaFX modules, `opens` lets the FXML loader access annotated private members, and `exports` exposes the public application package.
- `Launcher.java`: `main` is Java's entry point. `Application.launch` starts JavaFX.
- `HelloApplication.java`: `start` receives the window; `FXMLLoader.load` reads XML; `Scene` holds the content; `stage.show` displays it.
- `hello-view.fxml`: `VBox` stacks controls, `fx:controller` names the controller, `fx:id` identifies the label, and `onAction` names the click method.
- `HelloController.java`: `@FXML` allows the loader to inject the label and call the handler. `setText` changes what the user sees.
- In IntelliJ's Maven panel, **Lifecycle** contains build phases, **Plugins** contains build tools, **Dependencies** lists libraries, and **Repositories** lists local cache and Maven Central.

## Step 4: Align JavaFX versions

Change both `javafx-controls` and `javafx-fxml` from 21.0.6 to 25.0.3, reload Maven, and check both entries under **Dependencies**. The JavaFX library version is separate from the Java compiler's `<release>25</release>`. The Hello window should still run.

## Step 5: Build the login view

`views/login.fxml` is the View. Its `VBox` stacks a title, username label and `TextField`, password label and `PasswordField`, login `Button`, and message `Label`. `fx:id` values match fields in `LoginController`. `fx:controller` names the class the loader creates. The controller has only fields at this stage. `Launcher` now starts `LoginApplication`, which loads `views/login.fxml` into a 480 × 342 scene. The button has no action yet. `module-info.java` opens the controller package for FXML injection.

Read the FXML in order: `<?import ...?>` makes JavaFX classes available to the XML; the root `VBox` sets vertical layout, alignment, spacing, and preferred dimensions; `xmlns:fx` enables FXML-specific attributes; `fx:controller` identifies `LoginController`. Each `Label` displays text. `TextField` shows the username; `PasswordField` masks password characters. `promptText` is a hint, not entered data. `fx:id` is the bridge to a controller field, and `styleClass="title"` names a CSS class. The message label starts empty because no login attempt has happened.

`@FXML` above a private controller field allows the loader to connect that field to the node with the same `fx:id`. The Java field name, capitalization, and FXML ID must agree. The `Button` has an ID but no `onAction` yet, so clicking it does nothing.

## Step 6: Connect external CSS

The FXML root's `stylesheets="@../css/global.css"` goes one directory up from `views` and then into `css`. `.root` selects the root node. JavaFX CSS properties start with `-fx-`; `-fx-background-color` changes the background. Test with a visible color and then use `#f4f7fb`. No controller code changes.

## Step 7: Student task 1, style the form

Start from `step-6` on your own branch and style `global.css` yourself. Make the title, button, and both input fields visibly different while keeping text readable. Include one hover or focus state. Test with the mouse and Tab key. The `step-7` snapshot includes the instructor's example style for comparison, not a required design.

## Step 8: Add the Model

`LoginModel` has no JavaFX imports. `DEMO_USERNAME` and `DEMO_PASSWORD` keep the classroom pair in one place. `authenticate` compares both inputs, stores the username on success, clears it on failure, and returns a boolean. `getCurrentUsername` exposes the stored name for the later dashboard; `signOut` clears it for the later sign-out feature. The model knows nothing about fields, buttons, FXML, scenes, or stages. The login button still has no action.

Read the method line by line: `private static final` keeps each demo credential constant within the class. `private String currentUsername` stores mutable state for the current application run. `DEMO_USERNAME.equals(username)` checks the input without risking a null dereference on the constant. `&&` requires both username and password to match. On success, `currentUsername = username` records the name and `return true` reports success. On failure, `currentUsername = null` removes any old name and `return false` reports failure. The getter returns the name; `signOut()` clears it. The password is never stored as current state.

## Step 9: Connect the login Controller

`LoginApplication` creates one `LoginModel` field. `new Scene(loader.load(), 480, 342)` loads the view and creates its controller. Only then can `loader.getController()` return it. `controller.setModel(loginModel)` passes the existing model; it does not create another. The FXML button's `onAction="#handleLogin"` calls the annotated method. `getText` reads inputs, `isBlank` rejects empty or whitespace-only values, and `return` stops processing that case. The controller asks `loginModel.authenticate` to decide the result and sets a Bosnian message. The model still owns the credential check.

The order is essential: create `FXMLLoader`, call `load()` exactly once, call `getController()`, pass the model, then show the stage. `getController()` before `load()` has no created controller to return. `setModel` stores a reference to the **same** model object; it does not call `new LoginModel()`. The `final` application field prevents replacing that reference, but the model's `currentUsername` can still change. This is one model per application instance, not a global Singleton.

`handleLogin(ActionEvent event)` receives the button event. The method does not need event details in this example. It reads the text fields, rejects blank input, and asks the model about a nonblank pair. `@FXML` permits the FXML loader to call this method through `onAction`. The controller chooses the visible message; the model decides whether credentials match.

## Step 10: Check the three login outcomes

| Username | Password | Expected result |
| --- | --- | --- |
| Empty | `admin` | `Potrebno je unijeti oba podatka!` |
| `admin` | `wrong` | `Pogrešni prijavni podaci.` |
| `admin` | `admin` | `Uspješna prijava!` |

Clear both fields between attempts. The successful case still stays on the login screen. The dashboard is prepared in the next step.

## Step 11: Prepare the dashboard View and Controller

`views/dashboard.fxml` defines a centered `VBox`, a title, an empty `welcomeLabel`, and static confirmation text. It uses the same external CSS. Its `fx:controller` names `DashboardController`. `@FXML private Label welcomeLabel` is injected when the FXML is loaded. `setModel` receives the existing model and sets the greeting from `getCurrentUsername`. The app does not load the dashboard yet. The `setModel` line will run only after a later step loads the FXML and passes the model. The controller does not create a second model.

### Independent task: open the dashboard

Start from `step-11` on your own branch. Keep the existing login validation. After successful `admin` / `admin` authentication, show `dashboard.fxml` in the same window, pass the same model to its controller, and display `Dobro došli, admin!`. Blank or wrong credentials must stay on the login form. Create only one model per application instance. Compare your result with `step-12` after you have tried it.

Your checklist: one window remains open; both invalid cases stay on login; the successful case changes the scene; the welcome text comes from `getCurrentUsername`, not from a second hard-coded `admin` string.

## Step 12: Dashboard navigation solution

`LoginApplication` keeps the original `Stage`. Its `showDashboard()` loads `dashboard.fxml` once, retrieves `DashboardController`, passes the existing `LoginModel`, and replaces the scene on that stage. `LoginController` receives the application with `setApplication`; on successful authentication it asks the application to navigate. If FXML loading fails, it clears the login state and displays an error on the current form. There is still no sign-out button.

Read the navigation path in order: `start(Stage stage)` remembers the window, loads login FXML, receives the login controller, calls `setModel` and `setApplication`, then shows the stage. A successful click calls `showDashboard()` on the same application. That method loads dashboard FXML, gets its controller **after** loading, passes the same model, and sets a new scene on the stored stage. `stage.show()` is not needed again because the window already exists. A caught `IOException` means the view could not be loaded; the controller clears login state and reports the failure.
