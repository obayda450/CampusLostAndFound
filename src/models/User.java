
package models;

/**
 *
 * @author Admin
 */
public class User {
    private int ID;
    private String name;
    private String password;
    private String email;
    private String phoneNumber;

    public User(int ID, String name, String password, String email, String phoneNumber) {
        this.ID = ID;
        this.name = name;
        this.password = password;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    
}
