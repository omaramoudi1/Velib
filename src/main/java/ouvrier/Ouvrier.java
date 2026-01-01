package ouvrier;

import java.util.*;

import control.ControlCenter;
import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.Velo;

public abstract class Ouvrier {
    private List<Velo> velos = new ArrayList<>();
    private ControlCenter center;

    public Ouvrier(ControlCenter center) {
        velos = new ArrayList<>();
        this.center = center;
    }

    public void actionParInterval() {
        reprendre_velos_ouvriers();
        verifierVeloEnPanne();
    }

    // verifier les velos en pannes et les retirer de leurs stations
    // et les envoyé a la liste de velos
    public void verifierVeloEnPanne() {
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
                velosEtat();
            }
        }
    }

    // renvoyer les velos reparer au control center
    public void reprendre_velos_ouvriers() {
        if (velos.size() > 0) {
            boolean loop;
            Station min;
            boolean dist = false;
            do {
                loop = false;
                min = null;
                for (Station l : center.getStations()) {
                    if (min == null || l.size() < min.size()) {
                        min = l;
                    }
                }
                if (min != null && min.size() < min.getCapacity() && (velos.size() > 0)) {
                    Velo velo = velos.remove(0);
                    min.addBikes(velo);
                    velo.setEtat(EtatVehicule.DISPONIBLE);
                    loop = true;
                    dist = true;
                }

            } while (loop);
            if (dist) {
                System.out.println("On a distribuer les velos en attentes");
            }
            System.out.println("Le " + toString() + " a repare des velos \n");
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