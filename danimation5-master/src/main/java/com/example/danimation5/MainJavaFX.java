package com.example.danimation5;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class MainJavaFX  {


    public void start(Stage primaryStage) {

        Text helloText = new Text("Bonjour, JavaFX!");

        StackPane root = new StackPane();
        root.getChildren().add(helloText);


        Scene scene = new Scene(root, 300, 250);


        primaryStage.setTitle("Exemple JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
