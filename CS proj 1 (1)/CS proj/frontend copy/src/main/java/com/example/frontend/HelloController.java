package com.example.frontend;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static com.example.frontend.ShowAlert.showAlert;

public class HelloController {

    @FXML
    private PasswordField PasswordField;

    @FXML
    private TextField UsernameField;

    @FXML
    private Button button1;

    @FXML
    private Label welcomeText;

    private HttpClient httpClient = HttpClient.newHttpClient();

    @FXML
    void login(ActionEvent event) { //TODO: change method signature
        String username = UsernameField.getText();
        String password = PasswordField.getText();

        // Prepare JSON body for login request
        String jsonBody = String.format("{\"username\":\"%s\", \"password\":\"%s\"}", username, password);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/login"))  // login endpoint
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    Platform.runLater(() -> {
                        if (response.statusCode() == 200) {
                            welcomeText.setText("Login successful!");
                            FXMLLoader loader = new FXMLLoader(getClass().getResource("main-page.fxml"));
                            Parent root = null;
                            try {
                                root = loader.load();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                            Scene scene = new Scene(root);
                            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow(); // Get current stage
                            stage.setScene(scene);
                            stage.show();
                        } else if (response.statusCode() == 401) {
                            showAlert("Login Failed", "Wrong username or password.");
                        } else {
                            showAlert("Error", "Server error: " + response.statusCode());
                        }
                    });
                })
                .exceptionally(e -> {
                    Platform.runLater(() -> {
                        showAlert("Request Failed", "Error: " + e.getMessage());
                    });
                    return null;
                });
    }
    @FXML
    void goToSignUp(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("sign-up.fxml"));
        Parent root = loader.load();

        // Get current stage
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

        // Set new scene
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    }



