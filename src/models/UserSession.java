/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Admin
 */
public class UserSession {
    private static UserSession instance;
    private User currentUser;
    
    public static UserSession getInstance(){
        if(instance == null){
            instance = new UserSession();
        }
        return instance;
    }
    
    public void login(User user){
        this.currentUser = user;
    }
    
    public void logout(){
        this.currentUser = null;
    }
    
    public User getCurrnetUser(){
        return currentUser;
    }
}
