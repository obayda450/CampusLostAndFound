
package models;


public class Item {
    private String name;
    private String location;
    private String date;
    private String imagePath;

    public Item(String name, String location, String date, String imagePath) {
        this.name = name;
        this.location = location;
        this.date = date;
        this.imagePath = imagePath;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getImagePath() {
        return imagePath;
    }
    
    
}
