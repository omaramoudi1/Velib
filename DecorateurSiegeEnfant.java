public class DecorateurSiegeEnfant extends VeloDecorateur {
    public DecorateurSiegeEnfant(Velo v) { super(v); }
    @Override protected float surCout() { return 2.0f; }
}
