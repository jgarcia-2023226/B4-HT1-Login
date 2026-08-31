/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.controller;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import org.joaquingarcia.system.utils.ViewFactory;
/**
 *
 * @author HP
 */
public class MainMenuController {

    @FXML
    public void onLogout(MouseEvent event) {
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewLogin();
    }
}
