package edu.cegepvicto.gestiontravaux;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class GestionTravauxApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GestionTravauxApplication.class.getResource("fenetre-principale.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gestion de remises de travaux");
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}
