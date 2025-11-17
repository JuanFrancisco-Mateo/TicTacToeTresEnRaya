package org.juanfranciscomateo.tresenraya;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;
/**
 * Clase principal que lanza la aplicación JavaFX de Tres en Raya.
 * Se encarga de cargar la interfaz desde FXML, aplicarle el CSS.
 */
public class TicTacToe extends Application {
    /**
     * Método principal que se ejecuta al arrancar la aplicación.
     * @param primaryStage Ventana principal proporcionada por JavaFX.
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga la estructura visual definida en el archivo FXML.
        Parent root = FXMLLoader.load(getClass().getResource("/org/juanfranciscomateo/tresenraya/TicTacToe.fxml"));
        // Crea la escena y define el tamaño inicial.
        Scene scene = new Scene(root, 400, 500);
        // Aplica la hoja de estilos personalizada.
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        // Define el título de la ventana y asocia la escena a la ventana.
        primaryStage.setTitle("Tic Tac Toe - Tres en Raya");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}