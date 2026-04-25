
package views;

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
private VBox vboxItemsContainer; // هذا هو المكان الذي حدده زميلك سابقاً

@FXML
private void handleNewReportAction(ActionEvent event) {
    try {
        // تحميل صفحتك الجديدة التي أنشأتها قبل قليل
        Parent fxml = FXMLLoader.load(getClass().getResource("/views/NewReport.fxml"));
        
        // مسح العناصر القديمة (مثل Recent Items) وإضافة صفحة البلاغ الجديد
        vboxItemsContainer.getChildren().removeAll();
        vboxItemsContainer.getChildren().setAll(fxml);
        
    } catch (IOException ex) {
        // في حال حدث خطأ، سيطبع السبب هنا
        ex.printStackTrace();
    }
}
@FXML


    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
