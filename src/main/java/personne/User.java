package personne;

import java.util.List;
import java.util.Random;

import control.ControlCenter;
import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.*;

public class User extends Personne {
    private float fonds;
    private Velo velo;
    private ControlCenter center;

    public User(float fonds, String nom, ControlCenter center) {
        super(nom);
        this.fonds = fonds;
        this.center = center;
    }

    public void actionParInterval(ControlCenter center) {
        try {
            deposer_velo();
            retire_velo();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // le user rend un velo loué
    public void deposer_velo() {
        if (velo != null) {
            velo.setEtat(EtatVehicule.DISPONIBLE);
            velo.incrementerLocations();
            Station station;
            do {
                station = randomStation(center);
            } while (station.isFull());
            station.retourner_bike(velo);
            System.out.println(
                    "le " + toString() + " a depose le " + velo.toString() + " dans la " + station.toString() + "\n");
            velo = null;
           
        }
    }

    // le user retire un velo
    @Override
    public void retire_velo() {
        if (velo != null) {
            return;
        }
        try {
            Station stationRandom = randomStation(center);
            try {
                Velo veloRandom = randomVelo(stationRandom);
                float prix = veloRandom.cout();
                if (getUserBalance() >= prix) {
                    stationRandom.louer_velo(veloRandom);
                    veloRandom.setEtat(EtatVehicule.EN_LOCATION);
                    this.velo = veloRandom;
                    System.out.println(
                            "le " + toString() + " a retire un " + veloRandom.toString() + " de "
                                    + stationRandom.toString());
                    payer(prix);

                } else {
                    System.out.println(
                            "Le " + toString() + " n'as pas un solde suffisant pour louer un velo " + veloRandom
                                    + "\n"
                                    + "solde du " + toString() + " " + this.fonds
                                    + "\n" + "prix du velo: " + prix + "\n");
                    return;
                }
            } catch (RuntimeException e) {
                System.out.println("Le " + this.toString() + " a voulu louer un velo de la " + stationRandom.toString()
                        + " mais elle est vide");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // une station random
    public Station randomStation(ControlCenter center) {
        List<Station> stations = center.getStations();
        if (stations.size() > 0) {
            int random = randomNumber(stations.size());
            return stations.get(random);
        } else {
            throw new IllegalArgumentException("pas de station disponible");
        }
    }

    // un velo random d'une station en parametres
    public Velo randomVelo(Station station) {
        if (station.size() > 0) {
            int random = randomNumber(station.size());
            return station.getVelos().get(random);
        } else {
            throw new IllegalArgumentException("station vide");
        }
    }

    // un nombre aleatoire
    public int randomNumber(int n) {
        if (n > 0) {
            Random random = new Random();
            int nb = random.nextInt(n);
            return nb;
        } else {
            throw new IllegalArgumentException("n must be positive > 0");
        }
    }

    public float getUserBalance() {
        return this.fonds;
    }

    public void payer(float somme) {
        if (this.fonds >= somme) {
            this.fonds = fonds - somme;
            System.out.println(" et a paye :" + somme + "\n");
        } else {
            throw new RuntimeException(this.toString() + " n'a pas la somme a payer");
        }
    }

    public String toString() {
        return "User " + this.nom;
    }

    protected void setVeloForTest(Velo v) {
        this.velo = v;
    }

}
