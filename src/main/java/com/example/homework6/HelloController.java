package com.example.homework6;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class HelloController {

    @FXML
    private Text statusText;

    @FXML
    private VBox previousController = null;

    @FXML
    private void handleClick(MouseEvent event) {
        VBox clickedBox = (VBox) event.getSource();

        if (previousController != null) {
            previousController.setStyle("-fx-background-color: gray;");
        }
        previousController = clickedBox;
        String number = clickedBox.getUserData().toString();
        statusText.setText("controller " + number + " clicked");
        clickedBox.setStyle("-fx-background-color: red;");
    }
}

