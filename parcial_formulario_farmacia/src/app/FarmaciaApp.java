/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author ElThomy
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FarmaciaApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/views/formulario_farmacia.fxml"));
            
            Scene scene = new Scene(fxmlLoader.load());
            
            primaryStage.setTitle("Mi proyecto de Parcial - Registro de Productos Farmaceuticos");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo FXML. Asegúrate de que 'views/formulario_farmacia.fxml' exista.");
            e.printStackTrace();
        }
    }
  

    public static void main(String[] args) {
        launch(args);
    }
}
