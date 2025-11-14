import java.util.*;
public abstract class Ouvrier {
private List<Velo> velos;
private ControlCenter center;
public Ouvrier(){
    velos = new ArrayList<>(); 
}

//verifier les velos en pannes et les retirer de leurs stations 
// et les envoyé a la liste de velos
public void verifierVeloEnPanne(ControlCenter center){
boolean ajouter=false;    
for(Station st:center.getStations()){
    for(Velo velo:st.velos){
if (velo.nb_locations<=0){
velo.setEtat(EtatVehicule.HORS_SERVICE);
st.remove(velo);
velos.add(velo);
center.decrease_nb_bikes();
ajouter=true;
}
    }
}
if(ajouter){
    this.center=center;
    velosEtat();
}
}

//renvoyer les velos reparer au control center
public void reprendre_velos_ouvriers(){
    if(center!=null){
        for(Velo velo:velos){
            velo.setEtat(EtatVehicule.DISPONIBLE);
        }
center.ajouterVelosEnAttende(velos);
velos=null;
    }
}

//modifier l'etat des velos
public void velosEtat(){
    for(Velo velo:velos){
        velo.setEtat(EtatVehicule.EN_REPARATION);
    }
}

}