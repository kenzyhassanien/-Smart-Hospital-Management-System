/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

/**
 *
 * @author Lenovo
 */
public class LoginManager {
    
    private String username;
    private String password;

    public LoginManager(String username, String password) {
        this.username = "admin";
        this.password = "1234";
    }
    
    
        public boolean login(String enteredUsername, String enteredPassword) {

        if (enteredUsername == null||enteredPassword == null)
        {
            return false;
        }

        if (enteredUsername.trim().isEmpty()||enteredPassword.trim().isEmpty())
        {
            return false;
        }

        if (username.equals(enteredUsername)&& password.equals(enteredPassword))
        {
            return true;
        }

        return false;
    }
    
    
}
