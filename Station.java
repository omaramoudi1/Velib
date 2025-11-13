import java.util.ArrayList;
import java.util.List;

public class Station {

    protected List<Velo> velos;
    private boolean isEmpty;
    private boolean isFull;
    private final int capacity;
    private String nom;
    
// constructeur avec la capacité de la station
public Station(int capacity,String nom){
    this.capacity = capacity;
    this.velos = new ArrayList<>();
    isEmpty = true;
    isFull = false;
    this.nom=nom;
}    

// ajouter un velo à la station
public void addBikes(Velo bike) {
        if (!isFull) {
            this.velos.add(bike);
            verifyStatus();
            
        } else {
            // error
        }
    }

//gerer les boolean isEmpty et isFull    
private void verifyStatus(){
    if(velos.size()==0){
        setEmpty(true);
    }
    else{setEmpty(false);}
    if (velos.size()==capacity){
        setFull(true);
    } else{setFull(false);}
}

//la capacité de la station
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
public void setEmpty(boolean bool){
    this.isEmpty=bool;
}

// isFull true/false
public void setFull(boolean bool){
    this.isFull=bool;
}

//nb de velos disponible dans la station
public int size(){
    return velos.size();
}

// retirer le dernier velo de la station
public Velo remove(){
    Velo vl = velos.remove(velos.size()-1);
    verifyStatus();
    return vl;
}

// retirer le velo v de la station
public void remove(Velo velo){
    if(velos.contains(velo)){
 velos.remove(velo);
 verifyStatus();
    } else{
        // throw error
    }
}
 @Override
    public String toString(){
        return "Station " + this.nom;
    }

}
