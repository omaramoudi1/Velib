package vehicule.velo;
public class VeloElectrique extends Velo {


    @Override
    protected float prixBase() {
        return 7.0f;
    }
    public VeloElectrique(int n){
        super(n);
    }

    public String toString(){
        return "un velo electrique ";
    }
}