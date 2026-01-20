package com.exercice.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.exercice.models.Etudiant;

public class EtudiantDAO {

    private static final String SELECT_ALL =
        "SELECT nom, prenom, age, moyenne FROM etudiants";

    public List<Etudiant> findAll() {

        List<Etudiant> liste = new ArrayList<>();

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getInt("age"),
                    rs.getDouble("moyenne")
                );
                liste.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
    public void insert(Etudiant etudiant) {

        String sql = "INSERT INTO etudiants (nom, prenom, age, moyenne) VALUES (?, ?, ?, ?)";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, etudiant.getNom());
            ps.setString(2, etudiant.getPrenom());
            ps.setInt(3, etudiant.getAge());
            ps.setDouble(4, etudiant.getMoyenne());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}