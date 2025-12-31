package control;

import java.util.*;

import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.Velo;

public class ControlCenter {
    private List<Station> stations = new ArrayList<>();
    private int nbBikes = 0;
    private int nbRentedBikes = 0;
    protected List<Velo> velos_en_attente = new ArrayList<>();
    private int nb_bikes_disponible = nbBikes - nbRentedBikes;

    private static final ControlCenter controlCenter = new ControlCenter();

    // Constructeur
    private ControlCenter() {

    }

    public static ControlCenter getInstance() {
        return controlCenter;
    }

    // l'execution de programme à chaque interval de temps
    public void actionParInterval() {
        distribuerVelos(velos_en_attente);
        checkStations();
    }

    public void ajouterVelosEnAttende(List<Velo> velos) {
        velos_en_attente.addAll(velos);
    }

    // distribuer les velos reparé sur les stations(station vide en priorité)
    public void distribuerVelos(List<Velo> liste) {
        if (liste == null || liste.isEmpty()) {
            return;
        } else {
            boolean loop;
            Station min;
            boolean dist = false;
            do {
                loop = false;
                min = null;
                for (Station l : stations) {
                    if (min == null || l.size() < min.size()) {
                        min = l;
                    }
                }
                if (min != null && min.size() < min.getCapacity() && (liste.size() > 0)) {
                    Velo velo = liste.remove(0);
                    min.addBikes(velo);
                    addBike();
                    velo.setEtat(EtatVehicule.DISPONIBLE);
                    loop = true;
                    dist = true;
                }

            } while (loop);
            if (dist) {
                System.out.println("On a distribuer les velos en attentes");
            }
        }
    }

    // round robin methode pour redistribuer les velos entre les stations
    public void redistributing() {
        if (nb_bikes_disponible > 0) {
            int moyenne = nb_bikes_disponible / stations.size();
            int nbStatMin = moyenne;
            int nbStatMax = moyenne + 1;

            boolean loop;
            Station min;
            Station max;
            boolean dist = false;
            do {
                loop = false;
                min = null;
                max = null;
                for (Station l : stations) {
                    if (min == null || l.size() < min.size()) {
                        min = l;
                    }
                    if (max == null || l.size() > max.size()) {
                        max = l;
                    }
                }
                if (min != null && max != null && min.size() < nbStatMin && max.size() > nbStatMax) {
                    Velo v = max.remove();
                    min.addBikes(v);
                    loop = true;
                    dist = true;
                }
            } while (loop);
            if (dist) {
                System.out.println("On a redistribuer les velos sur tous les stations");
            }
        }

    }

    public void reset() {
        stations.clear();
        velos_en_attente.clear();
        nbBikes = 0;
        nbRentedBikes = 0;
        nb_bikes_disponible = 0;
    }

    public void checkStations() {
        for (Station station : stations) {
            station.verifyStatus();
            if (station.comptEmpty > 2 || station.comptFull > 2) {
                redistributing();
            }
        }
    }

    // decrementer le nb de velos loué
    public void decrease_nb_rented_bike() {
        this.nbRentedBikes -= 1;
    }

    // decrementer le nb de velos disponibles
    public void decrease_nb_bikes() {
        this.nbBikes -= 1;
    }

    // ajouter une station à la liste de stations
    public void addStation(Station station) {
        this.stations.add(station);
        for (Velo v : station.getVelos()) {
            addBike();
        }
    }

    // incrementer le nb de bike
    public void addBike() {
        this.nbBikes += 1;
    }

    // incrementer le nb de bikes loué
    public void addRentedBike() {
        this.nbRentedBikes += 1;
    }

    public List<Velo> getVelos_En_Attente() {
        return this.velos_en_attente;
    }

    public int getNbBikes() {
        return this.nbBikes;
    }

    public int getNbRentedBikes() {
        return this.nbRentedBikes;
    }

    public List<Station> getStations() {
        return this.stations;
    }
}