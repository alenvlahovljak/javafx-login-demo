package ba.unze.demo.controllers;

import ba.unze.demo.model.LoginModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML private Label welcomeLabel;

    private LoginModel loginModel;

    public void setModel(LoginModel loginModel) {
        this.loginModel = loginModel;
        welcomeLabel.setText("Dobro došli, " + loginModel.getCurrentUsername() + "!");
    }
}
