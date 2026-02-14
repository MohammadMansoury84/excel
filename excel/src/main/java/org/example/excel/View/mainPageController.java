package org.example.excel.View;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.excel.Controller.GridController;
import org.example.excel.HelloApplication;

import java.net.URL;
import java.util.ResourceBundle;

public class mainPageController implements Initializable {
    @FXML
    private TextField colInput;

    @FXML
    private Button createButton;

    @FXML
    private TextField rowInput;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        createButton.setOnMouseClicked(mouseEvent -> {
            int rows = Integer.parseInt(rowInput.getText());
            int cols = Integer.parseInt(colInput.getText());


            GridController.getGridController().createGrid(rows, cols);


            goToGridPage(rows, cols);

            rowInput.clear();
            colInput.clear();
        });
    }

    private void goToGridPage(int rows, int cols) {
        try {

            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("gridPage.fxml"));
            Scene scene = new Scene(loader.load(),1540,840  );
            HelloApplication.mainStage.setScene(scene);
            HelloApplication.mainStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}