package controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class DashboardController implements Initializable {
    @FXML
    private VBox vboxItemsContainer; 

    @FXML
    private void handleNewReportAction(ActionEvent event) {
        try {
            Parent fxml = FXMLLoader.load(getClass().getResource("/views/NewReport.fxml"));
            vboxItemsContainer.getChildren().removeAll();
            vboxItemsContainer.getChildren().setAll(fxml);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // --- اضف الكود الجديد هنا ---
    @FXML
    private void handleMyReportsAction(ActionEvent event) {
        try {
            // تحميل صفحة التقارير التي صممتها في السين بلدر
            Parent fxml = FXMLLoader.load(getClass().getResource("/views/MyReports.fxml"));
            
            // تنظيف الحاوية ووضع الصفحة الجديدة
            vboxItemsContainer.getChildren().setAll(fxml);
            
            System.out.println("تم تحميل صفحة My Reports بنجاح");
        } catch (IOException ex) {
            System.out.println("خطأ: تأكد من اسم الملف MyReports.fxml ومكانه في مجلد views");
            ex.printStackTrace();
        }
    }
    // -------------------------

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
}