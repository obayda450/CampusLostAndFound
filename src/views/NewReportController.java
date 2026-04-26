package views;



import java.io.File; // نحتاجه للتعامل مع ملف الصورة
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
import javafx.scene.image.Image; // لعرض الصورة
import javafx.scene.image.ImageView; // حاوية الصورة
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser; // نافذة اختيار الملفات

/**
 * FXML Controller class
 * @author DELL
 */
public class NewReportController implements Initializable {

    // --- العناصر الموجودة سابقاً ---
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

    // --- العناصر الجديدة لرفع الصورة (تأكد أن الـ fx:id مطابقة في Scene Builder) ---
    @FXML
    private StackPane imageContainer; 
    @FXML
    private Button uploadBtn;

    /**
     * ميثود لرفع الصورة وعرضها داخل المربع المقطع
     */
    @FXML
    private void handleUploadPhoto(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Item Photo");
        
        // السماح بالصور فقط
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        // فتح نافذة الاختيار
        File selectedFile = fileChooser.showOpenDialog(null);

        if (selectedFile != null) {
            // تحويل الملف إلى صورة
            Image image = new Image(selectedFile.toURI().toString());
            ImageView imageView = new ImageView(image);

            // جعل الصورة تملأ مساحة الـ StackPane بشكل متناسق
            imageView.setFitWidth(imageContainer.getWidth());
            imageView.setFitHeight(imageContainer.getHeight());
            imageView.setPreserveRatio(true); // الحفاظ على أبعاد الصورة الأصلية

            // مسح محتوى المربع (مثل الزر القديم) وإضافة الصورة مكانه
            imageContainer.getChildren().clear();
            imageContainer.getChildren().add(imageView);
            
            System.out.println("Image uploaded: " + selectedFile.getName());
        }
    }

    /**
     * ميثود حفظ البلاغ
     */
    @FXML
    private void handleSubmitReport(ActionEvent event) {
        String name = itemNameField.getText();
        String location = locationField.getText();
        String contact = contactArea.getText();
        
        String date = "";
        if (datePicker.getValue() != null) {
            date = datePicker.getValue().toString();
        }

        System.out.println("Item: " + name);
        System.out.println("Location: " + location);
        System.out.println("Date: " + date);
        System.out.println("Contact: " + contact);
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("تم حفظ البلاغ لـ: " + name);
        alert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // أي إعدادات أولية للواجهة توضع هنا
    }    
}