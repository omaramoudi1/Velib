public abstract class DecorateurAccessoire extends VeloDecorateur {
    public DecorateurAccessoire(Velo v) {
        super(v);
    }

    protected abstract float surcout();

    @Override
    public float cout() {
        return super.cout() + surcout();
    }
}