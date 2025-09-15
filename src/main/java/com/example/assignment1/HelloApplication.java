package com.example.assignment1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        HelloController helloController = new HelloController();
        HelloView helloView = new HelloView(helloController, stage);

        Scene scene = new Scene(helloView.getTabPane(), 800, 400);
        stage.setScene(scene);
        stage.setTitle("MTU Student Record System");

        helloController.initialize();
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}