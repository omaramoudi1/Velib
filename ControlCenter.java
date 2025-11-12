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
// envoyer les velos en pannes au technicien
distribuerVelosRepare(velos_en_attente);
redistributing();
retirer_velo(randomUser());

}

// un nombre aleatoire
public int randomNumber(int n){
    Random random = new Random();
    int nb = random.nextInt(n);
    return nb;
}


// un user aleatoire
public User randomUser(){
    int random = randomNumber(users.size());
    return users.get(random);
}

public void verifierVeloEnPanne(){
for(Station st:stations){
    for(Velo velo:st.velos){
if (velo.nb_locations<=0){
velo.setEtat(EtatVehicule.HORS_SERVICE);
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
    boolean vole = Math.random() < 0.5;
    if (vole){
       Random random = new Random();
       int numStatChoisie =random.nextInt(stations.size());
       Station statChoisie = stations.get(numStatChoisie);
       int numVeloChoisie = random.nextInt(statChoisie.velos.size());
       Velo veloChoisie = statChoisie.velos.get(numVeloChoisie);
       statChoisie.remove(veloChoisie);
       veloChoisie.setEtat(EtatVehicule.VOLE);
       decrease_nb_bikes();
       System.out.println("Un " + veloChoisie + "est volé");
    }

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
    Random random = new Random();
    int nbStation = random.nextInt(stations.size());    
    Station statChoisie = stations.get(nbStation);
    int nbVelo = random.nextInt(statChoisie.size());
    Velo veloChoisie = statChoisie.velos.get(nbVelo);
    int nbTours = random.nextInt(3) + 1;
    float prix = nbTours*veloChoisie.cout();
    if(user.getUserBalance() >= prix){
        user.retire_velo(veloChoisie, nbTours);
        user.payer(prix);
        statChoisie.remove(veloChoisie);
        addUser(user);
        decrease_nb_bikes();
        addRentedBike();
        veloChoisie.setEtat(EtatVehicule.EN_LOCATION);
}
    else{
        throw new IllegalArgumentException("Le User " + user + "n'as pas un solde suffisant pour louer un velo " + veloChoisie + "pour une duréé de " + nbTours);
}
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