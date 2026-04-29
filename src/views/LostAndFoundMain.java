/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package views;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
/**
 *
 * @author Admin
 */
public class LostAndFoundMain extends Application{
    
    @Override
    public void start(Stage stage) throws Exception{
Parent root = FXMLLoader.load(getClass().getResource("Dashboard.fxml"));
Scene scene = new Scene(root);

        stage.setScene(scene);
        // 2. السطر السحري: يجعل البرنامج يفتح مكبراً من أول لحظة
        //stage.setMaximized(true); 
        
        // 3. وضع عنوان للنافذة (اختياري)
        stage.setTitle("Amanah System");
        stage.show();
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //storage.DatabaseHandler.setupDatabase();
        
        launch(args);
    }
    
}
