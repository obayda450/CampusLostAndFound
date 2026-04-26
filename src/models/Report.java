package models;

public class Report {
    private String itemName;
    private String category;
    private String date;
    private String status;

    // Constructor
    public Report(String itemName, String category, String date, String status) {
        this.itemName = itemName;
        this.category = category;
        this.date = date;
        this.status = status;
    }

    // Getters (الضرورية جداً لـ JavaFX TableView ليعمل)
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
}