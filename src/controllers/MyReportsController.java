package controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import models.Report; // تأكد من استيراد كلاس الـ Model

public class MyReportsController implements Initializable {

    // --- الربط مع الواجهة (تأكد من مطابقة هذه الـ IDs في Scene Builder) ---
    @FXML private TableView<Report> reportsTable;
    @FXML private TableColumn<Report, String> colItemName;
    @FXML private TableColumn<Report, String> colCategory;
    @FXML private TableColumn<Report, String> colDate;
    @FXML private TableColumn<Report, String> colStatus;
    @FXML private ImageView backgroundImage;

    // القائمة التي ستحتوي على البيانات
    private ObservableList<Report> reportsList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // 1. ربط الأعمدة بخصائص كلاس Report (هذا هو السحر!)
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // 2. تحميل بيانات تجريبية (Mock Data) لتراها فوراً
        loadMockData();

        // 3. ربط القائمة بالجدول
        reportsTable.setItems(reportsList);
        
        System.out.println("My Reports Page Initialized with sample data.");
    }

    /**
     * تحميل بيانات تجريبية للتجربة (في المستقبل ستحصل عليها من قاعدة البيانات)
     */
    private void loadMockData() {
        reportsList.add(new Report("iPhone 13 (Blue)", "Electronics", "2026-04-26", "Pending Review"));
        reportsList.add(new Report("University ID Card", "Documents", "2026-04-20", "Found & Returned"));
        reportsList.add(new Report("Black Backpack", "Bags", "2026-04-15", "Case Closed"));
        reportsList.add(new Report("Scientific Calculator", "Electronics", "2026-04-10", "Pending Review"));
    }
}