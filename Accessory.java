public class Accessory{
    private double price;
    private String name;
private VehiculeType vehiculeType;
public Accessory(VehiculeType vehiculeType,String AccessoryName,double AccessoryPrice){
    setVehiculeType(vehiculeType);
    setAccessoryName(AccessoryName);
    setAccessoryPrice(AccessoryPrice);
}
 public String getAccessoryType(){
    return vehiculeType.getVehiculeName();
 }
    public String getAccessoryName(){
        return this.name;
    }

    public double getAccessoryPrice(){
        return this.price;
    }

    public void setAccessoryName(String name){
        this.name=name;
    }

    public void setVehiculeType(VehiculeType vehiculeType){
        this.vehiculeType = vehiculeType;
    }

    public void setAccessoryPrice(double price){
        this.price=price;
    }
}
