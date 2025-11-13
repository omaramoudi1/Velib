public class DecorateurPanier extends VeloDecorateur {
    public DecorateurPanier(Velo v) { super(v); }
    @Override protected float surCout() { return 1.0f; }

     @Override
    public String toString(){
        return interne.toString() + " avec Panier";
    }
}


