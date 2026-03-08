/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package regis.login;

/**
 *
 * @author Bintang
 */
public class Login extends User {
    // Constructor Login
    // Constructor
    public Login(String id, String username, String password) {
        super(id, username, password);
    }

    // Metode login
    public boolean login(String username, String password) {
        return username.equals(getUsername()) && password.equals(getPassword());
    }
}
