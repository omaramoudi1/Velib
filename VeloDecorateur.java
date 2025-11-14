public abstract class VeloDecorateur extends Velo {
    protected final Velo interne;

    public VeloDecorateur(Velo v,int n) {
        this.interne = v;
        super(n);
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