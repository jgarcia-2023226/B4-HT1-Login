/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.service;

import org.joaquingarcia.system.model.Users;
import org.joaquingarcia.system.repository.AuthenticationRepository;

/**
 *
 * @author HP
 */
public class AuthenticationService {

    private UserService userService = new UserService();
    private AuthenticationRepository authRepo
            = new AuthenticationRepository();

    public AuthenticationStatus login(String email, String password) {

        Users user = userService.getUserByEmail(email);

        if (user == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }

        Users loginUser = authRepo.login(email, password);

        if (loginUser != null) {
            return AuthenticationStatus.LOGIN_SUCCES;
        }

        return AuthenticationStatus.NOT_EXIST_USER;
    }
}
