public abstract class Velo extends Vehicule {
    protected abstract float prixBase();

    @Override
    public float cout() {
        return prixBase();
    }
}
