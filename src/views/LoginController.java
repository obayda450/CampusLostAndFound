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
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.User;
import models.UserSession;


/**
 * FXML Controller class
 *
 * @author Admin
 */
public class LoginController implements Initializable {

    @FXML
    private Label lblLogin;
    @FXML
    private TextField tfUsername;
    @FXML
    private PasswordField tfPassword;
    @FXML
    private Button btnLogin;
    @FXML
    private Hyperlink linkSignUp;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    @FXML
    public void handleLogin(ActionEvent event) {
        try{
            String phoneNumber = tfUsername.getText();
            String password = tfPassword.getText();
            
            if(phoneNumber.isEmpty() || password.isEmpty())
                throw new Exception("Please enter both phone number and password.");
            
            User foundUser = null;
            for(User u: User.usersList){
                if(u.getPhoneNumber().equals(phoneNumber) && u.getPassword().equals(password)){
                    foundUser = u;
                    break;
                }
            }
            
            if(foundUser == null)
                throw new Exception("Invalid phone number or password. Please try again.");
            
            UserSession.getInstance().login(foundUser);
            
            switchToDashboard(event);
            
        } catch(Exception ex){
            showAlert(ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void switchToDashboard(ActionEvent e){
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/views/Dashboard.fxml"));
            Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();
        } catch(IOException ex){
            showAlert("Error loading dashboard: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void showAlert(String message, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle("Amanah Sign In System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    @FXML
    private void SwitchToSignUp(ActionEvent e) {
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/views/SignUp.fxml"));
            Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch(IOException ex){
            showAlert("Error loading sign up page: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
}
