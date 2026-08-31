/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.repository;

/**
 *
 * @author informatica
 */
import java.sql.CallableStatement;
import java.sql.SQLException;
import org.joaquingarcia.system.config.ConexionDB;
import org.joaquingarcia.system.model.Users;
import java.sql.ResultSet;

public class UserRepository
        implements UserInterface {

    //CallableStatement
    private CallableStatement callSP;
    //ConexionDB
    private ConexionDB conexionDB
            = ConexionDB.getInstanciaConexionDB();

    public UserRepository() {

    }

    @Override
    public void create(Users user) {
        try {
            callSP = conexionDB.getConnection()
                    .prepareCall("{call sp_create_users(?,?,?,?,?)}");
            callSP.setString(1, user.getName());
            callSP.setString(2, user.getLastname());
            callSP.setString(3, user.getEmail());
            callSP.setString(4, user.getUser());
            callSP.setString(5, user.getPassword());
            callSP.execute();
            callSP.close(); // Liberar los recurso utilizados
        } catch (SQLException e) {
            System.out.println("Error al crear el usuario");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public Users getUserByEmail(String email) {
        Users user = null;

        try {
            callSP = conexionDB.getConnection()
                    .prepareCall("{call sp_get_user_by_email(?)}");

            callSP.setString(1, email);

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
            System.out.println("Error al buscar el usuario por email");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }

        return user;
    }

}
