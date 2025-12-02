package station;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import control.ControlCenter;
import vehicule.velo.Velo;

public class Station {

    protected List<Velo> velos;
    // private List<velo.Velo> velos;
    private boolean isEmpty;
    private boolean isFull;
    private final int capacity;
    public int comptEmpty;
    public int comptFull;
    private int comptVol;
    private String nom;
    private ControlCenter center;
    // constructeur avec la capacité de la station
    public Station(ControlCenter center,int capacity, String nom) {
        this.capacity = capacity;
        this.velos = new ArrayList<>();
        isEmpty = true;
        isFull = false;
        comptEmpty = 0;
        comptFull = 0;
        comptVol = 0;
        this.nom = nom;
        this.center=center;
    }

    public void incrementVol() {
        if (size() == 1) {
            comptVol += 1;
        }
    }

    public void vol() {

                Velo velo = velos.remove(0);
                System.out.println("Un " + velo.toString() + " est volé de la " + toString() + "\n");
                center.decrease_nb_bikes();
                verifyStatus();
            }
     

    public void incrementEmpty() {
        comptEmpty += 1;
    }

    public void incrementFull() {
        comptFull += 1;
    }

    public void retourner_bike(Velo velo){
        addBikes(velo);
        center.decrease_nb_rented_bike();
    }
        // ajouter un velo à la station
    public void addBikes(Velo bike) {
        try{
            this.velos.add(bike);
            verifyStatus();
            center.addBike();
        } catch(Exception e){
            System.out.println("Station pleine!");
        }
        
            
    }

    // gerer les boolean isEmpty et isFull
    public void verifyStatus() {
        if (velos.size() == 0) {
            setEmpty(true);
            incrementEmpty();
        } else {
            setEmpty(false);
            comptEmpty = 0;
        }
        if (velos.size() == capacity) {
            setFull(true);
            incrementFull();
        } else {
            setFull(false);
            comptFull = 0;
        }
        incrementVol();
        if (comptVol > 2 && velos.size() == 1) {
       essayer_voler();
        }
    }
public void essayer_voler(){
 Random random = new Random();
            int chance = random.nextInt(2);
            if (chance == 1) {
            vol();
            }
}
    public List<Velo> getVelos() {
        return this.velos;
    }


    // la capacité de la station
    public int getCapacity() {
        return this.capacity;
    }

    // station vide?
    public boolean isEmpty() {
        return this.isEmpty;
    }

    // station plein?
    public boolean isFull() {
        return this.isFull;
    }

    // isEmpty true/false
    public void setEmpty(boolean bool) {
        this.isEmpty = bool;
    }

    // isFull true/false
    public void setFull(boolean bool) {
        this.isFull = bool;
    }

    // nb de velos disponible dans la station
    public int size() {
        return velos.size();
    }

    // retirer le dernier velo de la station
    public Velo remove() {
        if(velos.size()>0){
        Velo vl = velos.remove(velos.size() - 1);
        verifyStatus();
        return vl;}
        else{
            throw new RuntimeException("station vide!");
        }
    }


    public void louer_velo(Velo velo){
        try{
        remove(velo);
        center.addRentedBike();
    }
        catch(Exception e){
            System.out.println(e);
        }

    }
    // retirer le velo v de la station
    public void remove(Velo velo) {
        if (velos.contains(velo)) {
            velos.remove(velo);
            verifyStatus();
            center.decrease_nb_bikes();
        } else {
            throw new IllegalArgumentException("Velo pas trouvable dans la station");
        }
    }

    public String toString() {
        return "Station " + this.nom;
    }
}
