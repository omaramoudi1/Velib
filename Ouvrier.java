import java.util.*;
public abstract class Ouvrier {
private List<Velo> velos;

public Ouvrier(){
    velos = new ArrayList<>(); 
}
public void reparer_velos(List<Velo> velos){
    this.velos=velos;
    velosEtat();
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
}