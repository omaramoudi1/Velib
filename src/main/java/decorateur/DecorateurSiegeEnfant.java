package decorateur;

import vehicule.velo.Velo;
import vehicule.velo.VeloDecorateur;

public class DecorateurSiegeEnfant extends VeloDecorateur {
    public DecorateurSiegeEnfant(Velo v, int n) {
        super(v, n);
    }

    @Override
    protected float surCout() {
        return 2.0f;
    }

    public String toString() {
        return interne.toString() + "avec Siege Enfant ";
    }
}
