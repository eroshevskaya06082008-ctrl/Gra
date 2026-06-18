package org.example.gra;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Launcher extends Application{
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        GameCanvas gameCanvas = new GameCanvas(800, 600);
        Group root = new Group(gameCanvas);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Breakout game");
        stage.setResizable(false);
        stage.show();
    }
}
