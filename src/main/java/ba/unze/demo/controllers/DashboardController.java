package ba.unze.demo.controllers;

import ba.unze.demo.LoginApplication;
import ba.unze.demo.model.LoginModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label errorLabel;

    private LoginModel loginModel;
    private LoginApplication application;

    public void setModel(LoginModel loginModel) {
        this.loginModel = loginModel;
        welcomeLabel.setText("Dobro došli, " + loginModel.getCurrentUsername() + "!");
    }

    public void setApplication(LoginApplication application) {
        this.application = application;
    }

    @FXML
    private void handleLogout() {
        try {
            application.showLogin();
            loginModel.signOut();
        } catch (IOException exception) {
            errorLabel.setText("Prijava se ne može otvoriti.");
            exception.printStackTrace();
        }
    }
}
