public abstract class Vehicule {
    private EtatVehicule etat = EtatVehicule.DISPONIBLE;
    private int compteurLocations = 0;

    public EtatVehicule getEtat() { return etat; }
    public void setEtat(EtatVehicule etat) { this.etat = etat; }

    public int getCompteurLocations() { return compteurLocations; }
    public void incrementerLocations() { compteurLocations++; }

    public abstract float cout();

}