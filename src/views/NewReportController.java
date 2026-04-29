/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package views;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import models.Item;
import models.UserSession;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class NewReportController implements Initializable {

    @FXML
    private TextField itemCategory;
    @FXML
    private TextField itemNameField;
    @FXML
    private TextField locationField;
    @FXML
    private TextArea contactArea;
    @FXML
    private StackPane imageContainer;
    @FXML
    private Button uploadBtn;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField itemTime;
    @FXML
    private Button handleSubmitReport;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleUploadPhoto(ActionEvent event) {
    }

    @FXML
    private void handleSubmitReport(ActionEvent event) {
        try{
            String name = itemNameField.getText();
            String location = locationField.getText();
            String description = contactArea.getText();
            String date = (datePicker.getValue() != null)? datePicker.getValue().toString() : "";
            String time = itemTime.getText();
            
            if(name.isEmpty() || location.isEmpty()){
                throw new Exception("Please fill in name and location.");
            }
            
            int currentUserId = UserSession.getInstance().getCurrnetUser().getId();
            
            int newID = Item.itemList.size() + 1;
            Item newItem = new Item(newID, name, location, description, date, time, "", currentUserId, "Found");
            
            
        }
    }
    
}
