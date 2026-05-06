package views;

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
    String phoneNumber = tfUsername.getText();
    String password = tfPassword.getText();

    User foundUser = storage.DatabaseHandler.validateLogin(phoneNumber, password);

    if(foundUser != null) {
        models.UserSession.getInstance().login(foundUser);
        switchToDashboard(event);
    } else {
        showAlert("Invalid credentials", Alert.AlertType.ERROR);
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
            stage.centerOnScreen();
            stage.show();
        } catch(IOException ex){
            showAlert("Error loading sign up page: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
}
