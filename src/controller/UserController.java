/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import dao.UserDAOinterface;
/**
 *
 * @author bagus
 */
public class UserController {
    
    private UserDAOinterface dao;
    
    public UserController(){
        dao = new UserDAO();
    }
    
    public boolean login(String username, String password){
        
        if(username.isEmpty() || password.isEmpty()){
            return false;
        }
        return dao.login(username, password);
    }
    
}
