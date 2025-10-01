import java.util.ArrayList;
import java.util.List;

public class Station {

    private List<Bike> nom = new ArrayList<>();
    private boolean isEmpty;
    private boolean isFull;
    private int capacity;

    
    public Station(int capacity) {
        this.capacity = capacity;
        this.isEmpty = true;
        this.isFull = false;
    }

    public void addBikes(Bike b) {
        if (!isFull) {
            nom.add(b);
            updateStatus();
        } else {
            System.out.println("Station is full, cannot add more bikes.");
        }
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
        updateStatus();
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean getIsEmpty() {
        return isEmpty;
    }

    // Retourne true si la station est pleine
    public boolean getIsFull() {
        return isFull;
    }

    // Méthode privée pour mettre à jour les statuts isEmpty et isFull
    private void updateStatus() {
        isEmpty = nom.isEmpty();
        isFull = nom.size() >= capacity;
    }
}
