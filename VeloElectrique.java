public class VeloElectrique extends Velo {


    @Override
    protected float prixBase() {
        return 7.0f;
    }
    public VeloElectrique(){
        this.nb_locations=3;
    }
}