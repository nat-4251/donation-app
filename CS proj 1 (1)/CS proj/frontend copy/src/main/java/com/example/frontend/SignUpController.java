package com.example.frontend;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static com.example.frontend.ShowAlert.showAlert;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;




public class SignUpController {
    @FXML
    private PasswordField PasswordField;

    @FXML
    private TextField UsernameField;

    @FXML
    private Text WelcomeText;

    private HttpClient httpClient = HttpClient.newHttpClient();

    @FXML
    void signUp(ActionEvent event) throws IOException {
        String username = UsernameField.getText();
        String password = PasswordField.getText();

        // Prepare JSON body for Sign up request
        String jsonBody = String.format("{\"username\":\"%s\", \"password\":\"%s\"}", username, password);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/api/signUp"))  // Sign up endpoint
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    Platform.runLater(() -> {
                        if (response.statusCode() == 200) {
                            // TODO: Optionally parse response.body() if backend returns session info or token
                            // Save session info locally if needed (e.g., in a singleton Session class)

                            // Switch scene to main-page.fxml
                            try {
                                FXMLLoader loader = new FXMLLoader(getClass().getResource("main-page.fxml"));
                                Parent root = loader.load();
                                Scene scene = new Scene(root);
                                Stage stage = (Stage) WelcomeText.getScene().getWindow();  // Get current stage
                                stage.setScene(scene);
                                stage.show();
                            } catch (IOException e) {
                                e.printStackTrace();
                                WelcomeText.setText("Error loading main page.");
                            }
                        } else if (response.statusCode() == 401) {
                            showAlert("Sign up Failed", "Wrong username or password.");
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

}
