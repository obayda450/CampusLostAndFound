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
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SignUpController implements Initializable {

    @FXML private VBox rootVBox; // تأكد من وضع fx:id للبطاقة البيضاء
    @FXML private TextField tfFullName;
    @FXML private TextField tfPhone;
    @FXML private TextField pfPassword;
    @FXML private Button btnSignUp;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // حل مشكلة المؤشر: البطاقة البيضاء تأخذ التركيز لكي يظهر الـ Prompt Text
        Platform.runLater(() -> rootVBox.requestFocus());

        // قيد الإدخال: منع الحروف ومنع تجاوز 12 خانة في رقم الجوال
        tfPhone.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 12) tfPhone.setText(oldValue);
            if (!newValue.matches("[\\d+]*")) {
                tfPhone.setText(newValue.replaceAll("[^\\d+]", ""));
            }
        });
    }

    @FXML
    private void handleSignUpAction(ActionEvent event) {
        String phone = tfPhone.getText();
        // Regex: يبدأ بـ 05 (10 أرقام) أو +966 (12 خانة)
        String phoneRegex = "^(05\\d{8}|\\+966\\d{9})$";

        if (phone.matches(phoneRegex)) {
            System.out.println("تم التسجيل بنجاح!");
            handleGoToLogin(event); // العودة للوج ان بعد النجاح
        } else {
            System.out.println("رقم الجوال غير صحيح (يجب أن يبدأ بـ 05 أو +966)");
            tfPhone.setStyle("-fx-border-color: red; -fx-background-color: transparent; -fx-border-width: 0 0 2 0;");
        }
    }

    @FXML
    private void handleGoToLogin(ActionEvent event) {
        try {
            Parent loginView = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            Scene scene = new Scene(loginView);
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            boolean isMaximized = window.isMaximized();
            window.setScene(scene);
            window.setMaximized(isMaximized);
            window.centerOnScreen();
            window.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}