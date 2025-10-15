public class VehiculeInit implements Vehicule{
private String name ;
private final double price;
private final int id;
private String vehiculeType_;


public VehiculeInit(int id, VehiculeType vehiculeType , String name){
    this.id=id;
    this.vehiculeType_=vehiculeType.getVehiculeName();
    this.price=vehiculeType.getVehiculePrice();
    this.name=name;
}
@Override
public String getVehiculeType(){
    return vehiculeType_;
}
@Override
    public String getName() {
return name;
    }
@Override
    public double getPrice() {
        return price;
    }
@Override
    public int getId() {
      return id;
    }

        @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicule)) return false;
        Vehicule other = (Vehicule) o;
        return this.id == other.getId();
    }
}
