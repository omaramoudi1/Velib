package decorateur;
import vehicule.velo.Velo;
import vehicule.velo.VeloDecorateur;


public class DecorateurPanier extends VeloDecorateur {
    public DecorateurPanier(Velo v,int n) { super(v,n); }
    @Override protected float surCout() { return 1.0f; }

    public String toString(){
        return interne.toString() + "avec Panier ";
    }
}


