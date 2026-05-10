/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package views;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.prefs.Preferences;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import models.Item;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class ItemCardController implements Initializable {

    @FXML
    private ImageView itemImage;
    @FXML
    private Label lblItemTitle;
    @FXML
    private Label lblLocation;
    @FXML
    private Label lblDate;
    @FXML
    private Label lblPhoneNumber;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    public void setData(Item item) {
        lblItemTitle.setText(item.getName());
        lblLocation.setText(item.getLocation());
        lblDate.setText(item.getDate());
        lblPhoneNumber.setText(item.getUserPhone());
        
        if(item.getImagePath() != null && !item.getImagePath().isEmpty()){
            itemImage.setImage(new Image(item.getImagePath()));
        }
    }
    
}
