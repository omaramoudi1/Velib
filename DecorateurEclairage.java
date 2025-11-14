public class DecorateurEclairage extends VeloDecorateur {
    public DecorateurEclairage(Velo v,int n) { super(v,n); }
    @Override protected float surCout() { return 0.5f; }

    public String toString(){
        return interne.toString() + "avec Eclairage ";
    }
}
