public class DecorateurEclairage extends DecorateurAccessoire {
    public DecorateurEclairage(Velo v) { super(v); }
    @Override protected float surcout() { return 0.5f; }
}
