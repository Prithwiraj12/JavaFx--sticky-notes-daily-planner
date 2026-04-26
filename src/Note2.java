/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package note2;

import java.awt.Image;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 *
 * @author {aNiS}
 */
public class Note2 extends Application {

    private static double xOffset = 0;
    private static double yOffset = 0;
  
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("startactivity.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        String image = Note2.class.getResource("/image/rsz_1sticky.png").toExternalForm();
        root.setStyle("-fx-background-image: url('" + image + "'); ");
//        primaryStage.setOnCloseRequest(e -> {
//            e.consume();
//            loader.<controller>getController().exit();
//        });
       // primaryStage.initStyle(StageStyle.TRANSPARENT);
        root.setOnMousePressed((javafx.scene.input.MouseEvent e) -> {

            xOffset = primaryStage.getX() - e.getScreenX();
            yOffset = primaryStage.getY() - e.getScreenY();
        });
        root.setOnMouseDragged((javafx.scene.input.MouseEvent e) -> {
            primaryStage.setX(e.getScreenX() + xOffset);
            primaryStage.setY(e.getScreenY() + yOffset);
        });

        primaryStage.setTitle("Noton");
        primaryStage.setScene(scene);
        primaryStage.initStyle(StageStyle.UNDECORATED);
        primaryStage.setX(1200);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
