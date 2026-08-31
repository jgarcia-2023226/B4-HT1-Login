/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.joaquingarcia.system.service.AuthenticationService;
import org.joaquingarcia.system.service.AuthenticationStatus;
import org.joaquingarcia.system.utils.ViewFactory;

/**
 *
 * @author informatica
 */
public class LoginController implements Initializable {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField pwdPassword;

    private AuthenticationService authService
            = new AuthenticationService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

    @FXML
    public void onLogin(MouseEvent event) {

        String email = txtEmail.getText().trim();
        String password = pwdPassword.getText().trim();

        AuthenticationStatus status
                = authService.login(email, password);

        switch (status) {
            case NOT_EXIST_USER ->
                System.out.println("El usuario no existe");

            case LOGIN_SUCCES -> {
                ViewFactory viewFacto = new ViewFactory();
                viewFacto.viewMainMenu();
            }

            default ->
                System.out.println("Error desconocido");
        }
    }

    @FXML
    public void onRegister(MouseEvent event) {
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewRegister();
    }
}
