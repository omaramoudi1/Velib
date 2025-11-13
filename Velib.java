import java.util.Timer;
import java.util.TimerTask;
public class Velib {
public static void main(String[] args) {
    ControlCenter center=new ControlCenter();
    Station station1 = new Station(10,"1");
    Station station2 = new Station(10,"2");
    Velo velo1 = new VeloClassique();
    Velo velo2 = new VeloElectrique();
    Velo velo3 = new VeloClassique();
    Velo velo4 = new VeloElectrique();
    Velo velo5 = new VeloClassique();
    Velo velo6 = new VeloElectrique();
    station1.addBikes(velo1);
    station1.addBikes(velo2);
    station1.addBikes(velo5);
    station2.addBikes(velo6);
    station2.addBikes(velo3);
    station2.addBikes(velo4);
    center.addStation(station2);
    center.addStation(station1);
    User user1 = new User(40.0f,"1");
    User user2 = new User(60.0f,"2");
 center.addUser(user1);
    center.addUser(user2);
    int interval=5;
    Timer timer=new Timer();
    timer.scheduleAtFixedRate(new TimerTask() {
       @Override
            public void run() {

               center.actionParInterval();
            } 
    }, 2L*1000*interval,2L*1000*interval);
}
}
