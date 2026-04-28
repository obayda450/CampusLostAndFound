package controllers;

import java.io.File;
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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;

public class NewReportController implements Initializable {

    // --- الربط مع الواجهة (تأكد من مطابقة هذه الأسماء في Scene Builder) ---
    @FXML private TextField itemNameField;
    @FXML private TextField locationField;
    @FXML private TextArea contactArea;
    @FXML private DatePicker datePicker;
    @FXML private Button handleSubmitReport;
    @FXML private StackPane imageContainer; 
    @FXML private Button uploadBtn;
    
    // الخانات الجديدة
    @FXML private TextField itemCategory; 
    @FXML private TextField itemTime;

    /**
     * ميثود رفع الصورة
     */
    @FXML
    private void handleUploadPhoto(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Item Photo");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(null);

        if (selectedFile != null) {
            Image image = new Image(selectedFile.toURI().toString());
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(imageContainer.getWidth());
            imageView.setFitHeight(imageContainer.getHeight());
            imageView.setPreserveRatio(true);

            imageContainer.getChildren().clear();
            imageContainer.getChildren().add(imageView);
        }
    }

    /**
     * ميثود حفظ البلاغ - معدلة لتكون آمنة من الانهيار (Crash Safe)
     */
    @FXML
    private void handleSubmitReport(ActionEvent event) {
        try {
            // التحقق من أن itemNameField مربوط فعلياً قبل طلب النص منه
            if (itemNameField == null) {
                System.out.println("Error: itemNameField is not linked in Scene Builder!");
                return;
            }

            String name = itemNameField.getText();
            String location = (locationField != null) ? locationField.getText() : "N/A";
            
            // طباعة للتأكد
            System.out.println("Submitting Report for: " + name);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("تم حفظ البلاغ بنجاح لـ: " + name);
            alert.showAndWait();
            
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // أي إعدادات عند فتح الصفحة
    }    
}