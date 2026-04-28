/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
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
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import models.User;
import models.UserSession;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class DashboardController implements Initializable {

    @FXML
    private Label lblUsername;
    @FXML
    private Button btnHome;
    @FXML
    private Button btnNewReport;
    @FXML
    private Button btnMyReports;
    @FXML
    private Button btnSignOut;
    @FXML
    private AnchorPane MainContentView;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        User current = UserSession.getInstance().getCurrnetUser();
        
        if(current != null){
            lblUsername.setText(current.getName());
        }
        
        loadView("/views/FoundItems.fxml");
    }
    
    @FXML
    public void handleLogout(ActionEvent e){
        UserSession.getInstance().logout();
        
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Amanah - Login");
            stage.centerOnScreen();
            stage.show();
            
            showAlert("Logged out successfully.", Alert.AlertType.INFORMATION);
        }catch(IOException ex){
            showAlert("Error during logout: " + ex.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    private void loadView(String fxmlPath){
        try{    
            Node node = FXMLLoader.load(getClass().getResource(fxmlPath));

            MainContentView.getChildren().setAll(node);
            
            //to let the view expand to the anchorpane size
            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);
            
        } catch(IOException e){
            showAlert("Error loading view: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void handleHome(ActionEvent event){
        loadView("/views/FoundItems.fxml");
    }
    
    @FXML
    private void handleNewReport(ActionEvent event) {
        loadView("/views/NewReport.fxml");
    }

    @FXML
    private void handleMyReports(ActionEvent event) {
        loadView("/views/MyReports.fxml");
    }
    
    
    @FXML
    private void showAlert(String message, Alert.AlertType type){
        Alert alert = new Alert(type);
        alert.setTitle("Amanah Sign In System");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    
}
