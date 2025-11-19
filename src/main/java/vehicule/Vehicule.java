package vehicule;

public abstract class Vehicule {
    protected EtatVehicule etat = EtatVehicule.DISPONIBLE;
    protected int compteurLocations = 0;
    protected int nb_locations;

    public Vehicule(int n) {
        this.nb_locations = n;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    public int getnb_location(){
        return this.nb_locations;
    }

    public int getCompteurLocations() {
        return compteurLocations;
    }

    public void incrementerLocations() {
        compteurLocations++;
    }

    public abstract float cout();

    public abstract String toString();
}