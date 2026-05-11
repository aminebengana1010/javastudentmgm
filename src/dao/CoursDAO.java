package dao;

import model.Cours;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoursDAO {

    public List<Cours> getAllCours() {
        List<Cours> list = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=GestionPresence;encrypt=true;trustServerCertificate=true;", "sa", "your_password");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM Cours");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cours c = new Cours();
                c.setIdCours(rs.getInt("idCours"));
                c.setNom(rs.getString("nom"));
                c.setJour(rs.getString("jour"));
                c.setHeure(rs.getString("heure"));
                c.setIdClasse(rs.getInt("idClasse"));
                c.setIdProfesseur(rs.getInt("idProfesseur"));
                list.add(c);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addCours(Cours cours) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost:1433;databaseName=GestionPresence;encrypt=true;trustServerCertificate=true;", "sa", "your_password");
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Cours (nom, jour, heure, idClasse, idProfesseur) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, cours.getNom());
            ps.setString(2, cours.getJour());
            ps.setString(3, cours.getHeure());
            ps.setInt(4, cours.getIdClasse());
            ps.setInt(5, cours.getIdProfesseur());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
