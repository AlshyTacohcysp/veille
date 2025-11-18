package com.veille.controllers;

import com.veille.models.Personne;
import com.veille.models.Database;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PersonneController {
    @FXML private TableView<Personne> personneTable;
    @FXML private TableColumn<Personne, String> nomColumn;
    @FXML private TableColumn<Personne, String> codeColumn;
    @FXML private TextField nomField;
    @FXML private TextField codeField;
    @FXML private TextField classeField;
    @FXML private TextField parentsField;
    @FXML private TextField ageField;
    @FXML private TextField domicileField;
    @FXML private TextField searchField;

    private ObservableList<Personne> personneData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Initialisation des colonnes
        nomColumn.setCellValueFactory(cellData -> cellData.getValue().nomPrenomsProperty());
        codeColumn.setCellValueFactory(cellData -> cellData.getValue().codeInfoProperty());

        // Chargement des données
        loadPersonnes();
    }

    private void loadPersonnes() {
        personneData.clear();

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM PERSONNE")) {

            while (rs.next()) {
                personneData.add(new Personne(
                        rs.getString("NOMPRENOMS"),
                        rs.getString("CODEINFO"),
                        rs.getString("CLASS"),
                        rs.getString("PARENTS"),
                        rs.getString("AGE"),
                        rs.getString("DOMICILE")
                ));
            }

            personneTable.setItems(personneData);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur de base de données", e.getMessage());
        }
    }

    @FXML
    private void handleAddPersonne() {
        if (isInputValid()) {
            Personne personne = new Personne(
                    nomField.getText(),
                    codeField.getText(),
                    classeField.getText(),
                    parentsField.getText(),
                    ageField.getText(),
                    domicileField.getText()
            );

            String sql = "INSERT INTO PERSONNE (NOMPRENOMS, CODEINFO, CLASS, PARENTS, AGE, DOMICILE) VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection conn = Database.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, personne.getNomPrenoms());
                pstmt.setString(2, personne.getCodeInfo());
                pstmt.setString(3, personne.getClasse());
                pstmt.setString(4, personne.getParents());
                pstmt.setString(5, personne.getAge());
                pstmt.setString(6, personne.getDomicile());

                pstmt.executeUpdate();
                personneData.add(personne);
                clearFields();
            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Erreur de base de données", e.getMessage());
            }
        }
    }

    @FXML
    private void handleUpdatePersonne() {
        Personne selected = personneTable.getSelectionModel().getSelectedItem();
        if (selected != null && isInputValid()) {
            selected.setNomPrenoms(nomField.getText());
            selected.setCodeInfo(codeField.getText());
            selected.setClasse(classeField.getText());
            selected.setParents(parentsField.getText());
            selected.setAge(ageField.getText());
            selected.setDomicile(domicileField.getText());

            String sql = "UPDATE PERSONNE SET CODEINFO = ?, CLASS = ?, PARENTS = ?, AGE = ?, DOMICILE = ? WHERE NOMPRENOMS = ?";

            try (Connection conn = Database.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, selected.getCodeInfo());
                pstmt.setString(2, selected.getClasse());
                pstmt.setString(3, selected.getParents());
                pstmt.setString(4, selected.getAge());
                pstmt.setString(5, selected.getDomicile());
                pstmt.setString(6, selected.getNomPrenoms());

                pstmt.executeUpdate();
                personneTable.refresh();
                clearFields();
            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Erreur de base de données", e.getMessage());
            }
        }
    }

    @FXML
    private void handleDeletePersonne() {
        Personne selected = personneTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            String sql = "DELETE FROM PERSONNE WHERE NOMPRENOMS = ?";

            try (Connection conn = Database.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, selected.getNomPrenoms());
                pstmt.executeUpdate();
                personneData.remove(selected);
            } catch (SQLException e) {
                e.printStackTrace();
                showAlert("Erreur de base de données", e.getMessage());
            }
        }
    }

    @FXML
    private void handleSearch() {
        String searchTerm = searchField.getText().toLowerCase();
        if (searchTerm.isEmpty()) {
            personneTable.setItems(personneData);
        } else {
            ObservableList<Personne> filteredData = FXCollections.observableArrayList();
            for (Personne personne : personneData) {
                if (personne.getNomPrenoms().toLowerCase().contains(searchTerm)) {
                    filteredData.add(personne);
                }
            }
            personneTable.setItems(filteredData);
        }
    }

    private boolean isInputValid() {
        // Validation des champs
        return true;
    }

    private void clearFields() {
        nomField.clear();
        codeField.clear();
        classeField.clear();
        parentsField.clear();
        ageField.clear();
        domicileField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}