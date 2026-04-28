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
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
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
    private VBox vboxItemsContainer;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        User current = UserSession.getInstance().getCurrnetUser();
        
        if(current != null){
            lblUsername.setText(current.getName());
        }
    }

    @FXML
    private void handleNewReportAction(ActionEvent event) {
    }

    @FXML
    private void handleMyReportsAction(ActionEvent event) {
    }
    
}
