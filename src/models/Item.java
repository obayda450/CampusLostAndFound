
package models;


public class Item {
    private int id;
    private String category;
    private String name;
    private String location;
    private String description;
    private String date;
    private String time;
    private String imagePath;
    private int userPhoneNumber;
    private String status;

    public Item(int id, String category, String name, String location, String description, String date, String time, String imagePath, int userPhoneNumber, String status) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.location = location;
        this.description = description;
        this.date = date;
        this.time = time;
        this.imagePath = imagePath;
        this.userPhoneNumber = userPhoneNumber;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getImagePath() {
        return imagePath;
    }

    public int getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setUserPhoneNumber(int userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
}
