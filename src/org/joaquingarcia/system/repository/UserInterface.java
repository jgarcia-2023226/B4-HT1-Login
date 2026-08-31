/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.joaquingarcia.system.repository;

import org.joaquingarcia.system.model.Users;
/**
 *
 * @author informatica
 */
public interface UserInterface {
   void create (Users user);
  
   Users getUserByEmail(String email);
}
