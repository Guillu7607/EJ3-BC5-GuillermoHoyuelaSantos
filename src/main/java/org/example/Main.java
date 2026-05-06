package org.example;

import javafx.scene.Scene;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane; // Usamos un layout simple
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button1 = new Button("Botón 1");
        Label label = new Label("Mensaje inicial");
        button1.setOnAction(e -> {
            label.setText("Mensaje cambiado");
        });
        HBox hBox = new HBox();
        hBox.getChildren().add(button1);
        hBox.getChildren().add(label);
        StackPane root = new StackPane();
        root.getChildren().add(hBox);
        Scene scene = new Scene(root, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}