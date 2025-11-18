package ouvrier;

import java.util.*;

import control.ControlCenter;
import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.Velo;

public abstract class Ouvrier {
    private List<Velo> velos = new ArrayList<>();
    private ControlCenter center;

    public Ouvrier() {
        velos = new ArrayList<>();
    }

    public void actionParInterval(ControlCenter center) {
        reprendre_velos_ouvriers();
        verifierVeloEnPanne(center);
    }

    // verifier les velos en pannes et les retirer de leurs stations
    // et les envoyé a la liste de velos
    public void verifierVeloEnPanne(ControlCenter center) {
        boolean ajouter = false;
        for (Station st : center.getStations()) {
            if (!st.isEmpty()) {

                Iterator<Velo> it = st.getVelos().iterator();
                while (it.hasNext()) {
                    Velo velo = it.next();
                    if (velo.getCompteurLocations() >= velo.getnb_location()) {
                        velo.setEtat(EtatVehicule.HORS_SERVICE);

                        it.remove();

                        velos.add(velo);
                        center.decrease_nb_bikes();
                        ajouter = true;

                    }
                }
            }
            if (ajouter) {
                this.center = center;
                velosEtat();
            }
        }
    }

    // renvoyer les velos reparer au control center
    public void reprendre_velos_ouvriers() {
        if (center != null) {
            for (Velo velo : velos) {
                velo.setEtat(EtatVehicule.DISPONIBLE);
            }
            center.ajouterVelosEnAttende(velos);
            System.out.println("Le " + toString() + " a reparé des velos \n");
            velos.clear();
        }
    }

    // modifier l'etat des velos
    public void velosEtat() {
        for (Velo velo : velos) {
            velo.setEtat(EtatVehicule.EN_REPARATION);
        }
    }

    public abstract String toString();
}