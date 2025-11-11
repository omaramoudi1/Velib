public class VeloClassique extends Velo {
    @Override
    protected float prixBase() {
        return 5.0f;
    }
    public VeloClassique(){
        this.nb_locations=4;
    }
}