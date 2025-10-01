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
    user = new ArrayList<>();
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

public void redistributing(){
    // À completer ...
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