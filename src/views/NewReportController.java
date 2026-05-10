/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package views;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import models.Item;
import models.User;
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
    private Button btnSubmitReport;
    
    private String selectedImagePath;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleUploadPhoto(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Item Image");
        
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);
        
        if (selectedFile != null) {
            selectedImagePath = selectedFile.toURI().toString();
            
            Image image = new Image(selectedImagePath);
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(imageContainer.getWidth());
            imageView.setFitHeight(imageContainer.getHeight());
            imageView.setPreserveRatio(true);

            imageContainer.getChildren().clear();
            imageContainer.getChildren().add(imageView);
        }
        
    }

    
    @FXML
private void handleSubmitReport(ActionEvent event) {
    // 1. Get values from fields
    String name = itemNameField.getText();
    String loc = locationField.getText();
    String desc = contactArea.getText();
    String date = (datePicker.getValue() != null) ? datePicker.getValue().toString() : "";
    String time = itemTime.getText();

    // 2. Simple Validation
    if (name.isEmpty() || loc.isEmpty()) {
        showAlert("Please enter at least the Item Name and Location.", Alert.AlertType.WARNING);
        return;
    }

    // 3. Create Item and Save
    try {
        User currentUser = models.UserSession.getInstance().getCurrnetUser();
        
        int newID = Item.itemList.size() + 1;
        Item newItem = new Item(newID, name, loc, desc, date, time, selectedImagePath, "Found", currentUser.getPhoneNumber(), currentUser.getId());

        if (storage.DatabaseHandler.insertItem(newItem)) {
            showAlert("Report saved successfully!", Alert.AlertType.INFORMATION);
            clearFields();
        } else {
            showAlert("Failed to save report. Check console for details.", Alert.AlertType.ERROR);
        }
    } catch (NullPointerException e) {
        showAlert("Session Error: User not logged in correctly.", Alert.AlertType.ERROR);
    }
}
    
    private void clearFields(){
        itemNameField.clear();
        locationField.clear();
        contactArea.clear();
        datePicker.setValue(null);
        itemTime.clear();
        imageContainer.getChildren().clear();
        selectedImagePath = "";
    }
    
    private void showAlert(String message, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle("Amanah Sign In System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
}
