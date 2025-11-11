public class DecorateurEclairage extends VeloDecorateur {
    public DecorateurEclairage(Velo v) { super(v); }
    @Override protected float surCout() { return 0.5f; }
}
