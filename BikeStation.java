import java.util.ArrayList;
import java.util.List;

public class BikeStation {

    private List<Velo> bikes;
    private boolean isEmpty;
    private boolean isFull;
    private final int capacity;

    

public BikeStation(int capacity){
    this.capacity=capacity;
    bikes = new ArrayList<Velo>();
    isEmpty = true;
    isFull = false;
}    

public void addBikes(Velo bike) {
        if (!isFull) {
            this.bikes.add(bike);
            verifyStatus();
            
        } else {
            // error
        }
    }

private void verifyStatus(){
    if(bikes.size()==0){
        setEmpty(true);
    }
    else{setEmpty(false);}
    if (bikes.size()==capacity){
        setFull(true);
    } else{setFull(false);}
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
