
package models;

/**
 *
 * @author Admin
 */
public class User {
    private String name;
    private String password;
    private String phoneNumber;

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
    
    
}
