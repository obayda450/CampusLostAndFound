
package models;

/**
 *
 * @author Admin
 */
public class User {
    private int id;
    private String name;
    private String password;
    private String phoneNumber;
    public static java.util.ArrayList<User> usersList = new java.util.ArrayList<>();

    public User(int id, String name, String password, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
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
