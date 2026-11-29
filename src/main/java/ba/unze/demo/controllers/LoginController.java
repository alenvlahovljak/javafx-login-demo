package ba.unze.demo.controllers;

import ba.unze.demo.model.LoginModel;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label messageLabel;

    private LoginModel loginModel;

    public void setModel(LoginModel loginModel) {
        this.loginModel = loginModel;
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isBlank() || password.isBlank()) {
            messageLabel.setText("Potrebno je unijeti oba podatka!");
            return;
        }

        if (loginModel.authenticate(username, password)) {
            messageLabel.setText("Uspješna prijava!");
        } else {
            messageLabel.setText("Pogrešni prijavni podaci.");
        }
    }
}
