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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController implements Initializable {

    @FXML
    private Label lblUsername;
    @FXML
    private TextField tfUsername;
    @FXML
    private Label lblPassword;
    @FXML
    private PasswordField tfPassword;
    @FXML
    private Label lblLogin;
    @FXML
    private Button btnLogin;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // أي كود تريد تشغيله عند فتح الصفحة
    }    
    
    @FXML
    public void btnLoginListener(ActionEvent event) {
        String username = tfUsername.getText();
        String password = tfPassword.getText();
        
        // شرط بسيط: لو اسم المستخدم admin وكلمة المرور 123
        if (username.equals("admin") && password.equals("123")) {
            try {
                // 1. تحميل صفحة الداشبورد
                Parent dashboardView = FXMLLoader.load(getClass().getResource("/views/Dashboard.fxml"));
                Scene dashboardScene = new Scene(dashboardView);

                // 2. الحصول على النافذة الحالية (Stage)
                Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
                
                // 3. تبديل المشهد وتوسيط النافذة
                window.setScene(dashboardScene);
                window.centerOnScreen();
                window.show();
                
            } catch (IOException ex) {
                System.out.println("خطأ: لم نجد ملف Dashboard.fxml!");
                ex.printStackTrace();
            }
        } else {
            // هنا تقدر تغير لون الليبل أو تظهر رسالة خطأ للمستخدم
            System.out.println("البيانات خاطئة، حاول مرة أخرى.");
        }
    }
}