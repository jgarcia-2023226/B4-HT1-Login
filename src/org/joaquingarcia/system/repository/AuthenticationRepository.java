/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.repository;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.joaquingarcia.system.config.ConexionDB;
import org.joaquingarcia.system.model.Users;

/**
 *
 * @author HP
 */
public class AuthenticationRepository
        implements AuthenticationInterface {

    //CallableStatement
    private CallableStatement callSP;

    //ConexionDB
    private ConexionDB conexionDB
            = ConexionDB.getInstanciaConexionDB();

    public AuthenticationRepository() {

    }

    @Override
    public Users login(String email, String password) {

        Users user = null;

        try {
            callSP = conexionDB.getConnection()
                    .prepareCall("{call sp_login_users(?,?)}");

            callSP.setString(1, email);
            callSP.setString(2, password);

            ResultSet result = callSP.executeQuery();

            if (result.next()) {
                user = new Users();

                user.setName(result.getString("name"));
                user.setLastname(result.getString("lastname"));
                user.setEmail(result.getString("email"));
                user.setUser(result.getString("user"));
                user.setPassword(result.getString("password"));
                user.setId_user(result.getString("id_user"));
            }

            result.close();
            callSP.close();

        } catch (SQLException e) {
            System.out.println("Error al iniciar sesión");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return user;
    }
}
