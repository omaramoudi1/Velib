import java.util.Timer;
import java.util.TimerTask;
public class Velib {
public static void main(String[] args) {
    ControlCenter center=new ControlCenter();
    Station station1 = new Station(10);
    Station station2 = new Station(10);
    Velo velo1 = new VeloClassique();
    Velo velo2 = new VeloElectrique();
    Velo velo3 = new VeloClassique();
    Velo velo4 = new VeloElectrique();
    station1.addBikes(velo1);
    station1.addBikes(velo2);
    station2.addBikes(velo3);
    station2.addBikes(velo4);
    center.addStation(station2);
    center.addStation(station1);
    int interval=10;
    Timer timer=new Timer();
    timer.scheduleAtFixedRate(new TimerTask() {
       @Override
            public void run() {
               center.actionParInterval();
            } 
    }, 2L*1000*interval,2L*1000*interval);
}
}
