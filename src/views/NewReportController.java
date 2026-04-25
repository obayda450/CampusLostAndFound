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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;



/**
 * FXML Controller class
 *
 * @author DELL
 */
public class NewReportController implements Initializable {

    @FXML
    private TextField itemNameField;
    @FXML
    private TextField locationField;
    @FXML
    private TextArea contactArea;
    @FXML
    private DatePicker datePicker;
    @FXML
    private Button handleSubmitReport;
@FXML
private void handleSubmitReport(ActionEvent event) {
    // 1. سحب البيانات من الخانات وتخزينها في متغيرات (Variables)
    String name = itemNameField.getText();
    String location = locationField.getText();
    String contact = contactArea.getText();
    
    // سحب التاريخ (نحتاج لتحويله لنص لكي نعرضه)
    String date = "";
    if (datePicker.getValue() != null) {
        date = datePicker.getValue().toString();
    }

    // 2. تجربة: طباعة البيانات في الكونسول (الأسفل في NetBeans) للتأكد
    System.out.println("Item: " + name);
    System.out.println("Location: " + location);
    System.out.println("Date: " + date);
    System.out.println("Contact: " + contact);
    
    // 3. إظهار رسالة تأكيد للمستخدم (Alert)
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Success");
    alert.setHeaderText(null);
    alert.setContentText("تم حفظ البلاغ لـ: " + name);
    alert.showAndWait();
}
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    
    
}
