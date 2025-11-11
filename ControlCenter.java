import java.util.*;

public class ControlCenter{
private List<Station> stations;
private int nbBikes;
private int nbRentedBikes;
private List<User> users;

public ControlCenter(){
    init();
}

private void init(){
    stations = new ArrayList<>();
    users = new ArrayList<>();
    nbBikes = 0;
    nbRentedBikes = 0;
}

public void addStation(Station station){
this.stations.add(station);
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

public void dropOff(){
    this.nbRentedBikes-=1;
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


public void redistributing(){
    int ecart = (nbBikes - nbRentedBikes)/stations.size();
    int nbStatMin;
    int nbStatMax;
    if(ecart<=4){
        nbStatMin = 2;
        nbStatMax = 6;
    }
    else if(ecart>=17){
        nbStatMin = 14;
        nbStatMax = 20;
    }
    else{
        nbStatMin = ecart - 3;
        nbStatMax = ecart + 3;
    }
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
} while (loop);}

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
   if (user.getUserBalance()<veloChoisi.cout()){
    // throw error
   }
   else{
    user.retire_velo(veloChoisi);
stationChoisie.remove(veloChoisi);
addRentedBike();
user.payer(veloChoisi.cout());
addUser(user);
   }}}

}

}


