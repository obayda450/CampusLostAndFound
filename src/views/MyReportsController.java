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
    
    private void loadUserReports(){
        
        int currentId = UserSession.getInstance().getCurrnetUser().getId();
        
        ObservableList<Item> myItems = FXCollections.observableArrayList();
        
        for(Item item: Item.itemList){
            if(item.getUserId() == currentId){
                myItems.add(item);
            }
        }
        
        reportsTable.setItems(myItems);
    }
    
    
    
}
