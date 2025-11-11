import java.util.*;


public class ControlCenter{
private List<Station> stations;
private int nbBikes;
private int nbRentedBikes;
private List<User> users;
private List<Velo> velos_en_attente;
private List<Velo> velos_en_panne;

public ControlCenter(){
    init();
}

private void init(){

    stations = new ArrayList<>();
    users = new ArrayList<>();
    velos_en_attente= new ArrayList<>();
    velos_en_panne = new ArrayList<>();
    nbBikes = 0;
    nbRentedBikes = 0;
   

}

public void addStation(Station station){
this.stations.add(station);
for(Velo v:station.velos){
    addBike();
}
}

public void addBike(){
    this.nbBikes+=1;
}

public void addRentedBike(){
    this.nbRentedBikes+=1;
}

public void addUser(User user){
    this.users.add(user);
}

public void actionParInterval(){
verifierVeloEnPanne();
distribuerVelosRepare(velos_en_attente);
redistributing();
}

public void verifierVeloEnPanne(){
for(Station st:stations){
    for(Velo velo:st.velos){
if (velo.nb_locations<=0){
velo.etat= EtatVehicule.HORS_SERVICE;
st.remove(velo);
velos_en_panne.add(velo);
}
    }
}
}

public void distribuerVelosRepare(List<Velo> liste){
   boolean loop;
    Station min;
    Station max;
    do{
        loop = false;
    min = null;
    for(Station l:stations){
        if(min == null || l.size() < min.size()) {min=l;}
    }
if(min!=null && min.size()<min.getCapacity() && (!liste.isEmpty())){
Velo velo=liste.removeLast();
min.addBikes(velo);
loop=true;
}

} while(loop);
}

public void velo_vole(){
    boolean vole = Math.random() < 0.3;

}
// round robin methode
public void redistributing(){
    int moyenne = (nbBikes - nbRentedBikes)/stations.size();
    int nbStatMin=moyenne;
    int nbStatMax=moyenne+1;
    
    boolean loop;
    Station min;
    Station max;
    do{
        loop = false;
    min = null;
    max = null;
    for(Station l:stations){
        if(min == null || l.size() < min.size()) {min=l;}
        if(max == null || l.size() > max.size()) {max = l;}
    }
if(min!= null && max!=null && min.size()<nbStatMin && max.size()>nbStatMax){
    Velo v = max.remove();
    min.addBikes(v);
    loop = true;
}
} while (loop);
}

public void retirer_velo(User user){

    int acc=0;
List<Integer> listAcc=new ArrayList<>();
    for(Station st:stations){
        if(st.size()>0){
            System.out.println("Station numero "+ (acc+1)+":"+st +"\n");
            listAcc.add(acc);
        }
        acc+=1;
    }
    System.out.println("Choisir une station:\n");
    Scanner input1 = new Scanner(System.in);
   int choix1 = input1.nextInt();
   if(!listAcc.contains(choix1)){
    // throw erreur
   } else{
Station stationChoisie = stations.get(choix1);
   System.out.println("Choisir votre velo:\n");
   Scanner input2 = new Scanner(System.in);
   int choix2 = input2.nextInt();
   if(choix2 > stationChoisie.size() + 1){
    // throw error
   }
   else{
   Velo veloChoisi = stationChoisie.velos.get(choix2);
      System.out.println("Choisir nb d'interval:\n");
   Scanner input3 = new Scanner(System.in);
   int choix3 = input3.nextInt();
   if (user.getUserBalance()<veloChoisi.cout()*choix3){
    // throw error
   }
   else{
    user.retire_velo(veloChoisi,choix3);
stationChoisie.remove(veloChoisi);
addRentedBike();
user.payer(veloChoisi.cout()*choix3);
addUser(user);
decrease_nb_bikes();
veloChoisi.nb_locations-=1;
   }}}
}

public void deposer_velo(User user){
    Velo vel=user.depose_velo();
velos_en_attente.add(vel);
addBike();
decrease_nb_rented_bike();
}

public void decrease_nb_rented_bike(){
    this.nbRentedBikes-=1;
}

public void decrease_nb_bikes(){
    this.nbBikes-=1;
}

public void getUsers(){
    for(User user: users){
        System.out.println(user);
    }
}

public int getNbBikes(){
    return this.nbBikes;
}

public int getNbRentedBikes(){
    return this.nbRentedBikes;
}

}