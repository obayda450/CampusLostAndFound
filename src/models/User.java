
package models;

/**
 *
 * @author Admin
 */
public class User {
    private String name;
    private String password;
    private String phoneNumber;
    public static java.util.ArrayList<User> usersList = new java.util.ArrayList<>();

    public User(String name, String password, String phoneNumber) {
        this.name = name;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassword() {
        return password;
    }
    
    
}
