import java.util.ArrayList;
import java.util.List;

public class Station {

    private List<Vehicule> bikes = new ArrayList<>();
    private boolean isEmpty;
    private boolean isFull;
    private int capacity;

    

public Station(int capacity){
    init(capacity);
}    

public void init(int capacity) {
        this.capacity = capacity;
        setEmpty(true);
        setFull(false);
        this.bikes = new ArrayList<>();
    }


public void addBikes(Vehicule bike) {
        if (!isFull) {
            this.bikes.add(bike);
            verifyStatus();
            
        } else {
            System.out.println("Station is full, cannot add more bikes.");
        }
    }

private void verifyStatus(){
    if(bikes.size()==1){
        setEmpty(false);
    }
    if (bikes.size()==capacity){
        setFull(true);
    }
}

public int getCapacity() {
        return this.capacity;
    }

public boolean isEmpty() {
        return this.isEmpty;
    }

    
public boolean isFull() {
        return this.isFull;
    } 

    
public void setEmpty(boolean bool){
    this.isEmpty=bool;
}

public void setFull(boolean bool){
    this.isFull=bool;
}
}
