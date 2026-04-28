/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.User;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class SignUpController implements Initializable {

    @FXML
    private VBox rootVBox;
    @FXML
    private TextField tfFullName;
    @FXML
    private TextField tfPhone;
    @FXML
    private TextField pfPassword;
    @FXML
    private Button btnSignUp;
    @FXML
    private Hyperlink linkLogin;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    public void handleSignUp(ActionEvent event) {
        try{
            String name = tfFullName.getText();
            String phoneNumber = tfPhone.getText();
            String password = pfPassword.getText();
            
            if(name.isEmpty() | phoneNumber.isEmpty() | password.isEmpty())
                throw new Exception("Please fill all the fileds.");
            
            if(!phoneNumber.matches("05\\d{8}"))
                throw new Exception("Phone number must start with 05 and be 10 digits.");
            
            User newUser = new User(name, password, phoneNumber);
            
            User.usersList.add(newUser);
            showAlert("Account created, please log in.", Alert.AlertType.INFORMATION);
            
            switchToLogin(event);
            
        } catch(Exception e){
            showAlert(e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    @FXML
    private void showAlert(String message, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle("Amanah System Message");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    @FXML
    public void switchToLogin(ActionEvent e){
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            
            Stage stage = (Stage)((Node) e.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }catch(IOException ex){
            showAlert("Error loading login page: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
}
