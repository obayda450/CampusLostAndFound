package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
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

    @FXML private TextField tfUsername;
    @FXML private PasswordField tfPassword;
    @FXML private Button btnLogin;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // حل مشكلة المؤشر: نسحب التركيز من التكست فيلد ونضعه على الزر عند الفتح
        Platform.runLater(() -> btnLogin.requestFocus());
    }    
    
    @FXML
    public void btnLoginListener(ActionEvent event) {
        String username = tfUsername.getText();
        String password = tfPassword.getText();
        
        if (username.equals("admin") && password.equals("123")) {
            navigateTo(event, "/views/Dashboard.fxml");
        } else {
            System.out.println("البيانات خاطئة، حاول مرة أخرى.");
        }
    }

    @FXML
    private void handleGoToSignUp(ActionEvent event) {
        // ننتقل لصفحة الساين اب عند الضغط على الرابط
        navigateTo(event, "/views/SignUp.fxml");
    }

    // ميثود مساعدة لتغيير الصفحات بسهولة
    private void navigateTo(ActionEvent event, String path) {
        try {
            Parent view = FXMLLoader.load(getClass().getResource(path));
            Scene scene = new Scene(view);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            boolean isMaximized = window.isMaximized();
            window.setScene(scene);
            window.centerOnScreen();
            window.setMaximized(isMaximized);

            window.show();
        } catch (IOException ex) {
            System.out.println("خطأ في تحميل الصفحة: " + path);
            ex.printStackTrace();
        }
    }
}