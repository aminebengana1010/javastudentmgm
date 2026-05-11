package dao;

import model.Etudiant;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    private static List<Etudiant> etudiants = new ArrayList<>();
    private static int nextId = 1;

    public List<Etudiant> getAllEtudiants() {
        return new ArrayList<>(etudiants);
    }

    public void addEtudiant(Etudiant etudiant) {
        etudiant.setIdEtudiant(nextId++);
        etudiants.add(etudiant);
    }

    public Etudiant getEtudiantById(int id) {
        return etudiants.stream()
                .filter(e -> e.getIdEtudiant() == id)
                .findFirst()
                .orElse(null);
    }
}
