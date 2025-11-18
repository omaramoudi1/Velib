package utilisateur;

public class Technicien extends Ouvrier {
    private String nom;

    public Technicien(String nom) {
        super();
        this.nom = nom;
    }

    public String toString() {
        return "Ouvrier " + this.nom;
    }
}