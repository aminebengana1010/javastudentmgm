package dao;

import model.Classe;
import java.util.ArrayList;
import java.util.List;

public class ClasseDAO {

    private static List<Classe> classes = new ArrayList<>();
    private static int nextId = 1;

    static {
        // Initialiser les classes 3IIRG1 à 3IIRG10
        for (int i = 1; i <= 10; i++) {
            classes.add(new Classe(nextId++, "3IIRG" + i, "Génie Informatique"));
        }
    }

    public List<Classe> getAllClasses() {
        return new ArrayList<>(classes);
    }

    public void addClasse(Classe classe) {
        classe.setIdClasse(nextId++);
        classes.add(classe);
    }

    public void deleteClasse(int idClasse) {
        classes.removeIf(c -> c.getIdClasse() == idClasse);
    }
}
