import java.util.Timer;
import java.util.TimerTask;
public class Velib {
public static void main(String[] args) {
    ControlCenter center=new ControlCenter();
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
