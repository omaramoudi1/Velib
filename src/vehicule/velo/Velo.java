package vehicule.velo;
import vehicule.Vehicule;

public abstract class Velo extends Vehicule {
    protected abstract float prixBase();
public Velo(int n){
    super(n);
}
    @Override
    public float cout() {
        return prixBase();
    }
}
