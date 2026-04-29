/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package views;

import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import models.Item;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class FoundItemsController implements Initializable {

    @FXML
    private VBox vboxItemsContainer;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadRecentItems();
    }   
    
    private void loadRecentItems(){
        vboxItemsContainer.getChildren().clear();
        
        try{
            Collections.reverse(Item.itemList);
            for(Item item: Item.itemList){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/ItemCard.fxml"));
                Node node = loader.load();
                
                ItemCardController controller = loader.getController();
                controller.setData(item);
                
                vboxItemsContainer.getChildren().add(node);
                
                VBox.setVgrow(node, Priority.NEVER);
            }
        } catch(IOException e){
            showAlert("Error loading item: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    
    private void showAlert(String message, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle("Amanah Sign In System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
