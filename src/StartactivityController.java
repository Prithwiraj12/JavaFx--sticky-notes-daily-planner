/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package note2;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * FXML Controller class
 *
 * @author Prithwiraj
 */
public class StartactivityController implements Initializable {

    /**
     * Initializes the controller class.
     */
    private static double xOffset = 0;
    private static double yOffset = 0;
    @FXML private Button kita;
    @FXML private AnchorPane full;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }

    @FXML
    public void pressButton(ActionEvent event) throws Exception {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("note2.fxml"));
            Parent root1 = (Parent) fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root1));
            stage.setOnCloseRequest(e -> {
                e.consume();
                fxmlLoader.<controller>getController().exit();
            });
            root1.setOnMousePressed((javafx.scene.input.MouseEvent e) -> {

                xOffset = stage.getX() - e.getScreenX();
                yOffset = stage.getY() - e.getScreenY();
            });
            root1.setOnMouseDragged((javafx.scene.input.MouseEvent e) -> {
                stage.setX(e.getScreenX() + xOffset);
                stage.setY(e.getScreenY() + yOffset);
            });

            stage.setTitle("Noton");

            stage.initStyle(StageStyle.UNDECORATED);

            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
