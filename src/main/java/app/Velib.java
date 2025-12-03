package app;

import java.util.*;

import control.ControlCenter;
import decorateur.*;
import ouvrier.Technicien;
import personne.*;
import station.Station;
import vehicule.velo.*;

public class Velib {
   public static void main(String[] args) {
      ControlCenter center = new ControlCenter();
      List<User> users = new ArrayList<>();
      users.add(new User(400.0f, "1",center));
      users.add(new User(120.0f, "2",center));
      users.add(new User(70.0f, "3",center));

      Station station1 = new Station(center,18, "1");
      center.addStation(station1);

      Station station2 = new Station(center,20, "2");
      center.addStation(station2);

      Station station3 = new Station(center,16, "3");
      center.addStation(station3);

      Station station4 = new Station(center,20, "4");
      center.addStation(station4);

      Station station5 = new Station(center,17, "5");
      center.addStation(station5);
      Velo velo1 = new VeloClassique(3);  //classique
      Velo velo2 = new VeloElectrique(3);  //electrique

      Velo velo3 = new DecorateurEclairage(velo1, 3);   //classique + eclairage
      Velo velo4 = new DecorateurSiegeEnfant(velo1, 3);   //classique + siege
      Velo velo5 = new DecorateurPanier(velo1, 3);   // classique + panier

      Velo velo6 = new DecorateurEclairage(velo2, 3);  //electrique + eclairage
      Velo velo7 = new DecorateurSiegeEnfant(velo2, 3);  //electrique + siege
      Velo velo8 = new DecorateurEclairage(velo2, 3);  //electrique + eclairage

      Velo velo9 = new DecorateurEclairage(velo4, 3); // siege + eclairage + classique
      Velo velo10 = new DecorateurSiegeEnfant(velo5, 3); // siege + panier + classique
      Velo velo11 = new DecorateurEclairage(velo7, 3); // eclairage + siege + electrique

      Velo velo12 = new DecorateurPanier(velo3, 3); // panier + eclairage + classique
      Velo velo13 = new DecorateurPanier(velo6, 3); // panier + eclairage + electrique
      Velo velo14 = new DecorateurPanier(velo7, 3); // siege + panier + electrique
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
      Technicien tech = new Technicien("1",center);
      for (int i = 0; i < 10; i++) {
         System.out.println("\n tour " + (i + 1) + "\n");
         tech.actionParInterval();
         for (User user : users) {
            user.actionParInterval(center);
         }
         center.actionParInterval();
      }
   }
}
