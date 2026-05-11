package model;

public class Seance {

    private int idSeance;
    private int idCours;
    private String dateSeance;

    public Seance() {
    }

    public Seance(int idSeance, int idCours, String dateSeance) {
        this.idSeance = idSeance;
        this.idCours = idCours;
        this.dateSeance = dateSeance;
    }

    public int getIdSeance() {
        return idSeance;
    }

    public void setIdSeance(int idSeance) {
        this.idSeance = idSeance;
    }

    public int getIdCours() {
        return idCours;
    }

    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }

    public String getDateSeance() {
        return dateSeance;
    }

    public void setDateSeance(String dateSeance) {
        this.dateSeance = dateSeance;
    }

    @Override
    public String toString() {
        return "Seance " + idSeance + " - " + dateSeance;
    }
}
