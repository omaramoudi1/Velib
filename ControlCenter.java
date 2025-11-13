import java.util.*;


public class ControlCenter{
private List<Station> stations;
private int nbBikes;
private int nbRentedBikes;
private List<User> users;
private List<User> usersAvecVelo;
private List<Velo> velos_en_attente;
private List<Velo> velos_en_panne;
private List<Ouvrier> ouvriers;
private int nb_bikes_disponible=nbBikes-nbRentedBikes;
// Constructeur
public ControlCenter(){
    init();
}

// Constructeur
private void init(){

    stations = new ArrayList<>();
    users = new ArrayList<>();
    velos_en_attente= new ArrayList<>();
    velos_en_panne = new ArrayList<>();
    usersAvecVelo = new ArrayList<>();
    ouvriers= new ArrayList<>();
    nbBikes = 0;
    nbRentedBikes = 0;
   

}

// l'execution de programme à chaque interval de temps
public void actionParInterval(){
verifierVeloEnPanne();
reprendre_velos_ouvriers();
reparer_velos();
decrement_user_time_left();
check_user_time();
distribuerVelos(velos_en_attente);
redistributing();
start();
velo_vole();
incrementer_nb_pose_velos();
}

// retirer nbRetrait fois des velos par tour
public void start(){
    int nbRetrait = users.size()/3 + 1;
    
    for(int i=0;i<nbRetrait;i++){
        retirer_velo(randomUser());
    }
}

// envoyer la liste des velos en panne au technicien
public void reparer_velos(){
    if(velos_en_panne!=null){
        Technicien tech = new Technicien("");
        ouvriers.add(tech);
        tech.reparer_velos(velos_en_panne);
        System.out.println("on a envoye les velos en pannes à " + tech.toString() + "\n");
    }
}
//les ouvreies rends les velos qui ont repares
public void reprendre_velos_ouvriers(){
    if(ouvriers!=null){
    for(Ouvrier ouvrier:ouvriers){
        distribuerVelos(ouvrier.retirer_velos_reparer());
         System.out.println(ouvrier.toString() + "a rendu les velos reparé");
    }
   
    }
}

//verifier les velos en pannes et les retirer de leurs stations et les envoyé a la liste de velos en pannes
public void verifierVeloEnPanne(){
for(Station st:stations){
    for(Velo velo:st.velos){
if (velo.nb_locations<=0){
velo.setEtat(EtatVehicule.HORS_SERVICE);
st.remove(velo);
velos_en_panne.add(velo);
decrease_nb_bikes();
System.out.println("on a retirer " + velo.toString() + "de la station " + st.toString() + "parce qu il est en panne");
}
    }
}
}

//distribuer les velos reparé sur les stations(station vide en priorité)
public void distribuerVelos(List<Velo> liste){
    if (liste == null || liste.isEmpty()) {
        return;}
   boolean loop;
   Station min;
    do{
        loop = false;
    min = null;
    for(Station l:stations){
        if(min == null || l.size() < min.size()) {min=l;}
    }
if(min!=null && min.size()<min.getCapacity() && (liste.size()>0)){
Velo velo=liste.remove(0);
min.addBikes(velo);
addBike();
velo.setEtat(EtatVehicule.DISPONIBLE);
velo.nb_tours_non_retire=0;
loop=true;
}

} while(loop);
System.out.println("on a distribuer les velos en attente");
}

//incrementer le nb de tours dont le velo n'est pas utilisé
public void incrementer_nb_pose_velos(){
    for(Station station:stations){
        for(Velo velo:station.velos){
            velo.nb_tours_non_retire+=1;
        }
    }
}

//algorithm pour potentiellement voler un velo libre
public void velo_vole(){
       Station stationRandom = randomStation();
       Velo veloRandom = randomVelo(stationRandom);
       if(veloRandom.nb_tours_non_retire>=2){
       stationRandom.remove(veloRandom);
       veloRandom.setEtat(EtatVehicule.VOLE);
       decrease_nb_bikes();
       System.out.println(veloRandom.toString()+ " est volé");
       }
}

// round robin methode pour redistribuer les velos entre les stations
public void redistributing(){
    if(nb_bikes_disponible!=0){
    int moyenne = nb_bikes_disponible/stations.size();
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
}
 while (loop);
System.out.println("on a redistribuer les velos sur tous les stations");
}}

//laisser le user retier un velo aleatoire si il a un solde suffisant
public void retirer_velo(User user){
   Station stationRandom = randomStation();
    Velo veloRandom = randomVelo(stationRandom);
    int nbTours = randomNumber(3) + 1;
    float prix = nbTours*veloRandom.cout();
    if(user.getUserBalance() >= prix){
        user.retire_velo(veloRandom, nbTours);
        user.payer(prix);
        stationRandom.remove(veloRandom);
        addRentUser(user);
        decrease_nb_bikes();
        addRentedBike();
        veloRandom.setEtat(EtatVehicule.EN_LOCATION);
        System.out.println(user.toString() + " à retirer un " + veloRandom.toString() );
}
    else{
        throw new IllegalArgumentException("Le User " + user + "n'as pas un solde suffisant pour louer un velo " + veloRandom + "pour " + nbTours + " tours.\n");
}
}

//le user rend un velo loué
public void deposer_velo(User user){
    Velo velo=user.depose_velo();
velos_en_attente.add(velo);
decrease_nb_rented_bike();
rendreVeloUser(user);
velo.nb_tours_non_retire=0;
velo.nb_locations+=1;
System.out.println(user.toString() + " a rendu le " + velo.toString() );
}

//decrementer le nombre de tours restant pour chaque user avec leurs velos
public void decrement_user_time_left(){
    for(User user:usersAvecVelo){
        user.decrement_tours_restants();
    }
}

//verifier si le user n'as plus de temps restant avec son velo
public void check_user_time(){
    for(User user:usersAvecVelo){
        if(user.get_nb_tour_restants()<=0){
            deposer_velo(user);
            usersAvecVelo.remove(user);
            addUser(user);
        }else{}
}}

//decrementer le nb de velos loué 
public void decrease_nb_rented_bike(){
    this.nbRentedBikes-=1;
}

//decrementer le nb de velos disponibles
public void decrease_nb_bikes(){
    this.nbBikes-=1;
}

// un nombre aleatoire
public int randomNumber(int n){
    if(n>0){
    Random random = new Random();
    int nb = random.nextInt(n);
    return nb;}
    else{
        throw new IllegalArgumentException("n must be positive > 0");
    }
}

// un user aleatoire
public User randomUser(){
    int random = randomNumber(users.size());
    return users.get(random);
}

//une station random
public Station randomStation(){
    if(stations.size()>0){
    int random = randomNumber(stations.size());
    return stations.get(random);
} else{
    throw new IllegalArgumentException("pas de station disponible");
}}

//un velo random d'une station en parametres
public Velo randomVelo(Station station){
    if(station.size()>0){
    int random = randomNumber(station.size());
    return station.velos.get(random);
}
else{
    throw new IllegalArgumentException("station vide");
}
}
// ajouter une station à la liste de stations
public void addStation(Station station){
this.stations.add(station);
for(Velo v:station.velos){
    addBike();
}
}

// incrementer le nb de bike
public void addBike(){
    this.nbBikes+=1;
}

// incrementer le nb de bikes loué
public void addRentedBike(){
    this.nbRentedBikes+=1;
}

// ajouter un User au liste de users
public void addUser(User user){
    this.users.add(user);
}
//deplacer user de la liste des users à la liste de users en possesion de velos
public void addRentUser(User user){
    if(this.users.contains(user)){
    this.users.remove(user);
    this.usersAvecVelo.add(user);}
    else{
        throw new IllegalArgumentException(user + " n'existe pas");
    }
}

//rendre le user à la liste des users 
public void rendreVeloUser(User user){
    if(this.usersAvecVelo.contains(user)){
    this.usersAvecVelo.remove(user);
    addUser(user);
    }
    else{
        throw new IllegalArgumentException(user + "n'as pas un vélo en possesion");
    }
}

//ecrire la liste des users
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