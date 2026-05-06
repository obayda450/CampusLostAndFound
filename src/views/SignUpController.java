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
    String name = tfFullName.getText();
    String phone = tfPhone.getText();
    String pass = pfPassword.getText();

    if(name.isEmpty() || phone.isEmpty() || pass.isEmpty()) {
        showAlert("All fields required", Alert.AlertType.ERROR);
        return;
    }

    if(storage.DatabaseHandler.addUser(name, phone, pass)) {
        showAlert("Account Created!", Alert.AlertType.INFORMATION);
        switchToLogin(event);
    } else {
        showAlert("Database Error!", Alert.AlertType.ERROR);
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
            stage.centerOnScreen();
            stage.show();
        }catch(IOException ex){
            showAlert("Error loading login page: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
}
