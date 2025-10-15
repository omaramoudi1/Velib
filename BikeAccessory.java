public class BikeAccessory implements Vehicule{
    private Vehicule vehicule;
   private Accessory accessory;
public BikeAccessory(Vehicule vehicule , Accessory accessory){
    if(accessory.getAccessoryType().equalsIgnoreCase(vehicule.getVehiculeType())) {  
    this.vehicule=vehicule;
    this.accessory=accessory;
    }
    else{
        System.err.println("accessory and vehicule not compatable");
    }
}
@Override
public String getName(){
       return vehicule.getName() + " " + accessory.getAccessoryName();
    }
@Override
public int getId(){
        return vehicule.getId();
    }
@Override
public double getPrice(){
        return vehicule.getPrice() + accessory.getAccessoryPrice();
    }
@Override    
public String getVehiculeType(){
return vehicule.getVehiculeType();
}
}
