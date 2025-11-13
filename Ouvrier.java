import java.util.*;
public abstract class Ouvrier {
private List<Velo> velos;
protected String nom;
public Ouvrier(String nom){
    velos = new ArrayList<>(); 
    this.nom=nom;
}
public void reparer_velos(List<Velo> velos){
    this.velos=velos;
    velosEtat();
    this.nom=nom;
}

public void velosEtat(){
    for(Velo velo:velos){
        velo.setEtat(EtatVehicule.EN_REPARATION);
    }
}

public List<Velo> retirer_velos_reparer(){
    List<Velo> veloL=velos;
    velos=null;
    return veloL;
}
@Override
public abstract String toString();
}