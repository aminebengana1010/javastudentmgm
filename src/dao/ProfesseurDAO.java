package dao;

import model.Professeur;

public class ProfesseurDAO {

    public Professeur login(String email, String motDePasse) {
        // Backend connection disabled - return dummy data
        return new Professeur(
            1,
            "TestProfesseur",
            email,
            email,
            motDePasse,
            false
        );
    }
}
