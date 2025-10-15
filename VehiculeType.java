public class VehiculeType {
    private double price;
    private String name;

public VehiculeType(String vehiculeName,double vehiculePrice){
    setVehiculeName(vehiculeName);
    setVehiculePrice(vehiculePrice);
}

    public String getVehiculeName(){
        return this.name;
    }

    public double getVehiculePrice(){
        return this.price;
    }

    public void setVehiculeName(String name){
        this.name=name;
    }

    public void setVehiculePrice(double price){
        this.price=price;
    }

}
