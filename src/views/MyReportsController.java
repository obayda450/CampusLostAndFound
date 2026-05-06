/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package views;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import models.Item;
import models.UserSession;
import java.util.List;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class MyReportsController implements Initializable {

    @FXML
    private ImageView backgroundImage;
    @FXML
    private TableView<Item> reportsTable;
    @FXML
    private TableColumn<Item, String> colItemName;
    @FXML
    private TableColumn<Item, String> colDate;
    @FXML
    private TableColumn<Item, String> colStatus;
    @FXML
    private TableColumn<Item, String> colLocation;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colItemName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        loadUserReports();
    }    
    
    private void loadUserReports() {
    // 1. Get the current logged-in user's ID
    int currentId = models.UserSession.getInstance().getCurrnetUser().getId();
    
    // 2. Fetch only THEIR items from the database
    List<Item> dbItems = storage.DatabaseHandler.getUserReports(currentId);
    
    // 3. Convert to ObservableList for the TableView
    ObservableList<Item> myItems = FXCollections.observableArrayList(dbItems);
    
    // 4. Set the items to the table
    reportsTable.setItems(myItems);
    
    // Refresh table view to be sure
    reportsTable.refresh();
}
    
    
    
}
