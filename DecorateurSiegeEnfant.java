public class DecorateurSiegeEnfant extends VeloDecorateur {
    public DecorateurSiegeEnfant(Velo v) { super(v); }
    @Override protected float surCout() { return 2.0f; }

     @Override
    public String toString(){
        return interne.toString() + " avec Siege Enfant";
    }
}
