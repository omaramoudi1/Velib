import java.util.ArrayList;
import java.util.List;

public abstract class Station {

    protected List<Velo> velos;
    private boolean isEmpty;
    private boolean isFull;
    private final int capacity;

    

public Station(int capacity){
    this.capacity = capacity;
    this.velos = new ArrayList<>();
    isEmpty = true;
    isFull = false;
}    

public void addBikes(Velo bike) {
        if (!isFull) {
            this.velos.add(bike);
            verifyStatus();
            
        } else {
            // error
        }
    }

private void verifyStatus(){
    if(velos.size()==0){
        setEmpty(true);
    }
    else{setEmpty(false);}
    if (velos.size()==capacity){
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

public int size(){
    return velos.size();
}
public Velo remove(){
    Velo vl = velos.remove(velos.size()-1);
    return vl;
}
public void remove(Velo velo){
    if(velos.contains(velo)){
 velos.remove(velo);
    } else{
        // throw error
    }
}


}
