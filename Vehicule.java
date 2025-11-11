public abstract class Vehicule {
    protected EtatVehicule etat = EtatVehicule.DISPONIBLE;
    private int compteurLocations = 0;
    protected int nb_locations;

    public EtatVehicule getEtat() { return etat; }
    public void setEtat(EtatVehicule etat) { this.etat = etat; }

    public int getCompteurLocations() { return compteurLocations; }
    public void incrementerLocations() { compteurLocations++; }

    public abstract float cout();

}