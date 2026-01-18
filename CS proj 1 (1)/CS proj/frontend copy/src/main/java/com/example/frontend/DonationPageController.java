package com.example.frontend;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DonationPageController {

    @FXML
    void goHome(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main-page.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();  // Get current stage
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void goChats(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("chats-page.fxml"));
        Parent root = loader.load();

        // Get current stage
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // Set new scene
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    @FXML
    void goProfile(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("profile-page.fxml"));
        Parent root = loader.load();

        // Get current stage
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // Set new scene
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }
    @FXML
    void goAdmin(ActionEvent event) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("admin-page.fxml"));
        Parent root = loader.load();

        // Get current stage
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // Set new scene
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

    }

}
