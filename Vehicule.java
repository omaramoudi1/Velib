import java.util.UUID;

public abstract class Vehicule {
    private EtatVehicule etat = EtatVehicule.DISPONIBLE;
    private final String id ;
    private int compteurLocations = 0;

    public static String generateId() {
        return UUID.randomUUID().toString();
    }

    public Vehicule(){
        this.id=generateId();
    }

    public String getId(){
        return this.id;
    }
    public EtatVehicule getEtat() { return etat; }
    public void setEtat(EtatVehicule etat) { this.etat = etat; }

    public int getCompteurLocations() { return compteurLocations; }
    public void incrementerLocations() { compteurLocations++; }


    public abstract float cout();

}