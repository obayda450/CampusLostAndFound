/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package Chapter15;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class frmMyScreenController implements Initializable {

    @FXML
    private AnchorPane frmMyPane;
    @FXML
    private Label lblMsg;
    @FXML
    private TextField tfKM;
    @FXML
    private Label lblMiles;
    @FXML
    private TextField tfMiles;
    @FXML
    private Button btnCalc;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    public void btnCalcListener(){
        String tfKMstr = tfKM.getText();
        double milesVal =  Double.parseDouble(tfKMstr) * 1.6;
        tfMiles.setText("" + milesVal);
    }
    
}
