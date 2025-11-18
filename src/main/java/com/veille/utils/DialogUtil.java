package com.veille.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Modality;
import javafx.stage.StageStyle;

public class DialogUtil {

    public static void showInfo(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        styleAlert(alert);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void showError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        styleAlert(alert);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static boolean showConfirmation(String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        styleAlert(alert);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText(message);

        return alert.showAndWait().get() == ButtonType.OK;
    }

    private static void styleAlert(Alert alert) {
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.initStyle(StageStyle.TRANSPARENT);

        alert.getDialogPane().getStylesheets().add(
                DialogUtil.class.getResource("/com/veille/css/jarvis.css").toExternalForm());
        alert.getDialogPane().getStyleClass().add("alert-dialog");
    }
}