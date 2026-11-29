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

## Step 13: Sign out solution

`LoginApplication.showLogin()` creates a fresh login scene, so both input fields are empty after sign out. `DashboardController` receives the same application and model; its `handleLogout` loads the login view and then calls `loginModel.signOut()` to clear the current username. `dashboard.fxml` adds the **Odjavi se** button and an error label. If loading fails, the dashboard stays visible and shows an error. `step-13` and `main` are the completed example.

Read the return path: the FXML button's `onAction="#handleLogout"` invokes the annotated dashboard method. `application.showLogin()` creates a new login controller and new empty fields, but it **does not** create another model. `loginModel.signOut()` clears the old username after the new scene loads successfully. If loading fails, the catch block leaves the current dashboard visible and writes to `errorLabel`.

To practice separately, begin on `step-12` and add sign out yourself before comparing with `step-13`. Test blank input, wrong credentials, successful login, and return to an empty login form. These credentials are demonstration data only.

## Read the completed source file by file

Use this guide with `main` or `step-13`. Each row explains a meaningful line or small group of matching lines. Braces close the Java or XML block opened above them. Imports make the named types available to the file; they do not create objects.

### `pom.xml`

| Entry | Purpose |
| --- | --- |
| `<groupId>ba.unze</groupId>` | Identifies the organization or namespace of the Maven artifact. |
| `<artifactId>demo</artifactId>` | Identifies this project within the group. |
| `<version>1.0-SNAPSHOT</version>` | Marks a development version of the project. |
| `<project.build.sourceEncoding>UTF-8</...>` | Preserves characters such as `š` and `č` in source and resources. |
| `javafx-controls` | Provides the controls used by the UI, including labels, buttons, and text fields. |
| `javafx-fxml` | Provides `FXMLLoader` and FXML integration. |
| `junit-jupiter-*` with `<scope>test</scope>` | Keeps JUnit available only for tests. This exercise has no database or UI test suite. |
| `maven-compiler-plugin` and `<release>25</release>` | Compile source for Java 25. This fixes the generator's Java 8 setting. |
| `javafx-maven-plugin` and `<mainClass>...LoginApplication</mainClass>` | Tell Maven which JavaFX application to launch. |
| `--enable-native-access=javafx.graphics` | Allows JavaFX graphics to call the native methods it needs on JDK 25. |

### `module-info.java`

| Line | Purpose |
| --- | --- |
| `module ba.unze.demo {` | Names the Java module. This name also appears before `/` in Maven's `mainClass`. |
| `requires javafx.controls;` | Makes JavaFX controls available to code in this module. |
| `requires javafx.fxml;` | Makes FXML classes available. |
| `opens ba.unze.demo to javafx.fxml;` | Permits FXML access to the application package. |
| `opens ba.unze.demo.controllers to javafx.fxml;` | Permits injection and handler calls on private controller members marked `@FXML`. |
| `exports ba.unze.demo;` | Exposes the public application package to other modules. |

The model package needs no `opens` statement: FXML does not create or inject `LoginModel`.

### `Launcher.java` and `LoginApplication.java`

| Code | Purpose |
| --- | --- |
| `package ba.unze.demo;` | Places these classes in the application package. |
| `public static void main(String[] args)` | Gives Java a conventional entry point when launched from IntelliJ. |
| `Application.launch(LoginApplication.class, args)` | Starts the JavaFX lifecycle for `LoginApplication`. |
| `extends Application` | Lets JavaFX call `start(Stage)` after startup. |
| `private final LoginModel loginModel = new LoginModel();` | Creates one model for this application instance. `final` fixes the reference, while model state can change. |
| `private Stage stage;` | Keeps the original window so later navigation can reuse it. |
| `this.stage = stage;` | Stores the window supplied by JavaFX. |
| `showLogin(); stage.show();` | Creates the first scene, then displays the window once. |
| `new FXMLLoader(LoginApplication.class.getResource("views/login.fxml"))` | Locates the login FXML under the application resource package. |
| `new Scene(loader.load(), 480, 342)` | Loads the FXML exactly once and gives its root a scene of the stated size. Loading also creates its controller. |
| `LoginController controller = loader.getController();` | Gets the controller created by that loader after `load()`. |
| `controller.setModel(loginModel);` | Gives the controller the existing model object. |
| `controller.setApplication(this);` | Lets the controller request a scene change from the application. |
| `stage.setTitle("Prijava")` and `stage.setScene(scene)` | Sets the window title and visible content for login. |
| `showDashboard()` | Repeats the loading sequence for `dashboard.fxml`, passes the same model to `DashboardController`, and replaces the scene on the same stage. |

There is no second `new LoginModel()` in either scene method. A new FXML load creates a new **controller**, not a new **model**.

### `LoginModel.java`

| Code | Purpose |
| --- | --- |
| `private static final String DEMO_USERNAME = "admin";` | Stores the fixed demo username in one place. |
| `DEMO_PASSWORD = "admin"` | Stores the fixed demo password for this classroom example. |
| `private String currentUsername;` | Holds the current login state in memory. Its initial value is `null`. |
| `authenticate(String username, String password)` | Receives plain input values and reports whether both match. |
| `DEMO_USERNAME.equals(username) && DEMO_PASSWORD.equals(password)` | Requires both comparisons to succeed. Calling `equals` on constants avoids a null receiver. |
| `currentUsername = username; return true;` | Records a successful login and reports success. |
| `currentUsername = null; return false;` | Clears old state and reports a failed login. |
| `getCurrentUsername()` | Lets the dashboard read the name without accessing the private field directly. |
| `signOut()` | Clears the current name. The password is never stored as current state. |

### `login.fxml` and `LoginController.java`

| Code | Purpose |
| --- | --- |
| Root `VBox` | Stacks all controls vertically and centers them. `prefWidth`, `prefHeight`, and `spacing` set size and gaps. |
| `stylesheets="@../css/global.css"` | Loads CSS from the sibling `css` directory. `..` moves up from `views`. |
| `fx:controller="ba.unze.demo.controllers.LoginController"` | Tells `FXMLLoader` which controller class to create. |
| `<Label text="Prijava" styleClass="title" />` | Displays the title and selects the `.title` CSS rule. |
| `TextField fx:id="usernameField"` | Defines the username input and links it to the matching `@FXML` field. |
| `PasswordField fx:id="passwordField"` | Defines masked password input and links it to its field. |
| `Button onAction="#handleLogin"` | Calls the controller method when clicked. The `#` names a method, not a CSS ID. |
| `Label fx:id="messageLabel"` | Receives validation and loading error messages. |
| `@FXML` on a private field or method | Allows the FXML loader to connect to that member through the module's `opens` rule. |
| `setModel(LoginModel loginModel)` | Stores the existing model reference; it does not create a model. |
| `setApplication(LoginApplication application)` | Stores the application object that owns scene navigation. |
| `getText()` | Reads the current values from both input controls. |
| `username.isBlank() || password.isBlank()` | Detects missing input, including input made only of spaces. |
| `return;` in the blank branch | Stops the handler before it calls the model. |
| `loginModel.authenticate(username, password)` | Asks the model to check credentials and update login state. |
| `application.showDashboard()` | Opens the dashboard only after the model returns `true`. |
| `catch (IOException exception)` | Handles a failed FXML load, clears login state, shows an error, and prints details for debugging. |

`ActionEvent event` represents the button action. This example does not inspect event details, but it shows that JavaFX can pass an event object to a handler.

### `dashboard.fxml` and `DashboardController.java`

| Code | Purpose |
| --- | --- |
| `<?import javafx.scene.control.Button?>` | Makes the `Button` type available to `dashboard.fxml`; without it, FXML loading fails. |
| `fx:controller="...DashboardController"` | Creates the controller for the dashboard view. |
| `Label fx:id="welcomeLabel"` | Gives the controller a place to show the current username. |
| `@FXML private Label welcomeLabel;` | Receives that label after FXML loading. |
| `setModel(LoginModel loginModel)` | Receives the existing model and reads `getCurrentUsername()` for the greeting. |
| `welcomeLabel.setText(...)` | Changes the visible welcome message. It runs after the model is passed. |
| `Button onAction="#handleLogout"` | Connects the sign-out button to the dashboard handler. This appears only from `step-13`. |
| `@FXML private Label errorLabel;` | Provides a visible error if returning to login fails. |
| `application.showLogin()` | Replaces the dashboard with a new login scene in the same stage. |
| `loginModel.signOut()` | Clears the shared model only after the new login view loads successfully. |

The complete event flow is: click **Prijava** → `LoginController` reads inputs → `LoginModel` decides → `LoginApplication` switches scenes → `DashboardController` reads the same model. The return flow is: click **Odjavi se** → `DashboardController` asks the application for a fresh login scene → the model clears its current username.

### `global.css`

`.root` styles the scene root, `.title` styles the title label, `.button` styles buttons, and `.text-field, .password-field` styles both kinds of input. `.button:hover` applies while the pointer is over a button; `:focused` applies while an input has keyboard focus. JavaFX property names start with `-fx-`. Change CSS to change appearance; keep input validation in the controller and credential rules in the model.
