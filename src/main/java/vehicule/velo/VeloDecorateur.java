package vehicule.velo;

public abstract class VeloDecorateur extends Velo {
    protected final Velo interne;

    public VeloDecorateur(Velo v, int n) {
        super(n);
        this.interne = v;

    }

    @Override
    public float prixBase() {
        return interne.prixBase();
    }

    @Override
    public float cout() {
        return interne.cout() + surCout();
    }

    protected abstract float surCout();
}