package ba.unze.demo;

import ba.unze.demo.controllers.LoginController;
import ba.unze.demo.model.LoginModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginApplication extends Application {
    private final LoginModel loginModel = new LoginModel();

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(LoginApplication.class.getResource("views/login.fxml"));
        Scene scene = new Scene(loader.load(), 480, 342);
        LoginController controller = loader.getController();
        controller.setModel(loginModel);
        stage.setTitle("Prijava");
        stage.setScene(scene);
        stage.show();
    }
}
