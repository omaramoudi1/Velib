import java.util.*;

import control.ControlCenter;
import decorateur.*;
import ouvrier.Technicien;
import station.Station;
import utilisateur.*;
import vehicule.velo.*;

public class Velib {
   public static void main(String[] args) {
      ControlCenter center = new ControlCenter();
      List<User> users = new ArrayList<>();
      users.add(new User(400.0f, "1"));
      users.add(new User(700.0f, "2"));
      // users.add(new User(800.0f, "3"));
      Station station1 = new Station(10, "1");
      Station station2 = new Station(15, "2");
      Station station3 = new Station(20, "3");
      Velo velo1 = new VeloClassique(10);
      Velo velo2 = new VeloElectrique(10);

      Velo velo3 = new DecorateurEclairage(velo1, 10);
      Velo velo4 = new DecorateurSiegeEnfant(velo1, 10);
      Velo velo5 = new DecorateurPanier(velo1, 10);

      Velo velo6 = new DecorateurEclairage(velo2, 10);
      Velo velo7 = new DecorateurSiegeEnfant(velo2, 10);
      Velo velo8 = new DecorateurEclairage(velo2, 10);

      Velo velo9 = new DecorateurEclairage(velo4, 10); // siege + eclairage + classique
      Velo velo10 = new DecorateurSiegeEnfant(velo5, 10); // siege + panier + classique
      Velo velo11 = new DecorateurEclairage(velo7, 10); // eclairage + siege + electrique

      Velo velo12 = new DecorateurPanier(velo3, 10); // panier + eclairage + classique
      Velo velo13 = new DecorateurPanier(velo6, 10); // panier + eclairage + electrique
      Velo velo14 = new DecorateurPanier(velo7, 10); // siege + panier + electrique
      station1.addBikes(velo1);
      station1.addBikes(velo2);
      station1.addBikes(velo3);
      station1.addBikes(velo4);
      station1.addBikes(velo5);
      station2.addBikes(velo6);
      station2.addBikes(velo7);
      station2.addBikes(velo8);
      station2.addBikes(velo9);
      station2.addBikes(velo10);
      station3.addBikes(velo11);
      station3.addBikes(velo12);
      station3.addBikes(velo13);
      station3.addBikes(velo14);
      center.addStation(station2);
      center.addStation(station1);
      center.addStation(station3);
      Technicien tech = new Technicien("1");
      for (int i = 0; i < 10; i++) {
         System.out.println("\n tour " + (i + 1) + "\n");
         tech.actionParInterval(center);
         for (User user : users) {
            user.actionParInterval(center);
         }
         center.actionParInterval();
      }
   }
}
