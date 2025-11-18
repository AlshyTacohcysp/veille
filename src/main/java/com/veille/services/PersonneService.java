package com.veille.services;

import com.veille.models.Database;
import com.veille.models.Personne;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonneService {
    public List<Personne> getAllPersonnes() throws SQLException {
        List<Personne> personnes = new ArrayList<>();
        String query = "SELECT * FROM PERSONNE";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Personne personne = new Personne(
                        rs.getString("NOMPRENOMS"),
                        rs.getString("CODEINFO"),
                        rs.getString("CLASS"),
                        rs.getString("PARENTS"),
                        rs.getString("AGE"),
                        rs.getString("DOMICILE")
                );
                personnes.add(personne);
            }
        }
        return personnes;
    }

    public Personne getPersonneByNom(String nomPrenoms) throws SQLException {
        String query = "SELECT * FROM PERSONNE WHERE NOMPRENOMS = ?";
        Personne personne = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nomPrenoms);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    personne = new Personne(
                            rs.getString("NOMPRENOMS"),
                            rs.getString("CODEINFO"),
                            rs.getString("CLASS"),
                            rs.getString("PARENTS"),
                            rs.getString("AGE"),
                            rs.getString("DOMICILE")
                    );
                }
            }
        }
        return personne;
    }

    public void addPersonne(Personne personne) throws SQLException {
        String query = "INSERT INTO PERSONNE (NOMPRENOMS, CODEINFO, CLASS, PARENTS, AGE, DOMICILE) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, personne.getNomPrenoms());
            stmt.setString(2, personne.getCodeInfo());
            stmt.setString(3, personne.getClasse());
            stmt.setString(4, personne.getParents());
            stmt.setString(5, personne.getAge());
            stmt.setString(6, personne.getDomicile());

            stmt.executeUpdate();
        }
    }

    // Other CRUD operations...
}