package com.veille.controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

public class MainController {
    @FXML private StackPane mainContainer;
    @FXML private ImageView background;
    @FXML private Circle statusLight;
    @FXML private Label systemStatus;
    @FXML private Button btnPersonne;
    @FXML private Button btnChretien;
    @FXML private Button btnCooperant;
    @FXML private Button btnInformations;

    @FXML
    private void initialize() {
        setupUI();
        animateBackground();
    }

    private void setupUI() {
        // Style JARVIS
        statusLight.setStyle("-fx-fill: #00ff00; -fx-effect: dropshadow(three-pass-box, #00ff00, 10, 0.5, 0, 0);");
        systemStatus.setText("Système opérationnel");

        // Boutons holographiques
        btnPersonne.setStyle(getHolographicButtonStyle());
        btnChretien.setStyle(getHolographicButtonStyle());
        btnCooperant.setStyle(getHolographicButtonStyle());
        btnInformations.setStyle(getHolographicButtonStyle());
    }

    private String getHolographicButtonStyle() {
        return "-fx-background-color: rgba(0, 150, 255, 0.3); " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0096ff; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 5px; " +
                "-fx-background-radius: 5px; " +
                "-fx-font-size: 14px; " +
                "-fx-padding: 10px 20px;";
    }

    private void animateBackground() {
        FadeTransition fadeTransition = new FadeTransition(Duration.seconds(5), background);
        fadeTransition.setFromValue(0.3);
        fadeTransition.setToValue(0.7);
        fadeTransition.setCycleCount(FadeTransition.INDEFINITE);
        fadeTransition.setAutoReverse(true);
        fadeTransition.play();
    }

    @FXML
    private void openPersonneManager() {
        // Code pour ouvrir la gestion des personnes
    }

    @FXML
    private void openChretienManager() {
        // Code pour ouvrir la gestion des chrétiens
    }

    @FXML
    private void openCooperantManager() {
        // Code pour ouvrir la gestion des coopérants
    }

    @FXML
    private void openInformationsManager() {
        // Code pour ouvrir la gestion des informations
    }
}