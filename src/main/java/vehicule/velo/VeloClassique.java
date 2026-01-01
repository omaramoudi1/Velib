package vehicule.velo;
public class VeloClassique extends Velo {
    @Override
    protected float prixBase() {
        return 5.0f;
    }
    public VeloClassique(int n){
       super(n);
    }
    public String toString(){
        return "velo classique ";
    }
}