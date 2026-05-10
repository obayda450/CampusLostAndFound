
package models;

import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class Item {
    private int id;
    private String name;
    private String location;
    private String description;
    private String date;
    private String time;
    private String imagePath;
    private String status;
    private String userPhone;
    private int userId;
    public static ObservableList<Item> itemList = FXCollections.observableArrayList();

    public Item(int id, String name, String location, String description, String date, String time, String imagePath, String status, String userPhone, int userId) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.date = date;
        this.time = time;
        this.imagePath = imagePath;
        this.status = status;
        this.userPhone = userPhone;
        this.userId = userId;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
    
}
