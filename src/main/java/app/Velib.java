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

      ControlCenter center = ControlCenter.getInstance();

      // ---------------- USERS ----------------
      List<User> users = new ArrayList<>();
      users.add(new User(300.0f, "U1", center));
      users.add(new User(180.0f, "U2", center));
      users.add(new User(120.0f, "U3", center));
      users.add(new User(90.0f, "U4", center));
      users.add(new User(60.0f, "U5", center));

      // ---------------- STATIONS ----------------
      Station s1 = new Station(center, 16, "Station-1");
      Station s2 = new Station(center, 15, "Station-2");
      Station s3 = new Station(center, 14, "Station-3");
      Station s4 = new Station(center, 10, "Station-4");
      Station s5 = new Station(center, 19, "Station-5");

      center.addStation(s1);
      center.addStation(s2);
      center.addStation(s3);
      center.addStation(s4);
      center.addStation(s5);

      // ---------------- VELOS : Station 1 ----------------
      s1.addBikes(new VeloClassique(10));
      s1.addBikes(new DecorateurEclairage(new VeloClassique(4), 10));
      s1.addBikes(new DecorateurPanier(new VeloClassique(1), 10));
      s1.addBikes(new DecorateurSiegeEnfant(new VeloClassique(5), 10));
      s1.addBikes(new DecorateurEclairage(new DecorateurPanier(new VeloClassique(3), 10), 10));
      s1.addBikes(new DecorateurSiegeEnfant(new DecorateurEclairage(new VeloClassique(2), 10), 10));

      s1.addBikes(new VeloElectrique(4));
      s1.addBikes(new DecorateurEclairage(new VeloElectrique(5), 10));
      s1.addBikes(new DecorateurPanier(new VeloElectrique(3), 10));
      s1.addBikes(new DecorateurSiegeEnfant(new VeloElectrique(4), 10));

      // ---------------- VELOS : Station 2 ----------------
      s2.addBikes(new VeloClassique(5));
      s2.addBikes(new DecorateurPanier(new VeloClassique(3), 10));
      s2.addBikes(new DecorateurEclairage(new VeloClassique(3), 10));
      s2.addBikes(new DecorateurSiegeEnfant(new VeloClassique(1), 10));
      s2.addBikes(new DecorateurEclairage(new DecorateurSiegeEnfant(new VeloClassique(2), 10), 10));

      s2.addBikes(new VeloElectrique(2));
      s2.addBikes(new DecorateurEclairage(new VeloElectrique(3), 10));
      s2.addBikes(new DecorateurPanier(new VeloElectrique(1), 10));
      s2.addBikes(new DecorateurSiegeEnfant(new VeloElectrique(1), 10));
      s2.addBikes(new DecorateurPanier(new DecorateurEclairage(new VeloElectrique(1), 10), 10));

      // ---------------- VELOS : Station 3 ----------------
      s3.addBikes(new VeloClassique(10));
      s3.addBikes(new DecorateurEclairage(new VeloClassique(2), 10));
      s3.addBikes(new DecorateurPanier(new VeloClassique(3), 10));
      s3.addBikes(new DecorateurSiegeEnfant(new VeloClassique(2), 10));

      s3.addBikes(new VeloElectrique(2));
      s3.addBikes(new DecorateurEclairage(new VeloElectrique(2), 10));
      s3.addBikes(new DecorateurPanier(new VeloElectrique(2), 10));
      s3.addBikes(new DecorateurSiegeEnfant(new VeloElectrique(1), 10));
      s3.addBikes(new DecorateurEclairage(new DecorateurPanier(new VeloElectrique(2), 10), 10));
      s3.addBikes(new DecorateurSiegeEnfant(new DecorateurEclairage(new VeloElectrique(2), 10), 10));

      // ---------------- VELOS : Station 4 ----------------
      s4.addBikes(new VeloClassique(3));
      s4.addBikes(new DecorateurPanier(new VeloClassique(2), 10));
      s4.addBikes(new DecorateurEclairage(new DecorateurPanier(new VeloClassique(2), 10), 10));
      s4.addBikes(new DecorateurSiegeEnfant(new VeloClassique(2), 10));
      s4.addBikes(new DecorateurEclairage(new DecorateurSiegeEnfant(new VeloClassique(2), 10), 10));

      s4.addBikes(new VeloElectrique(3));
      s4.addBikes(new DecorateurEclairage(new VeloElectrique(2), 10));
      s4.addBikes(new DecorateurPanier(new VeloElectrique(3), 10));
      s4.addBikes(new DecorateurSiegeEnfant(new VeloElectrique(2), 10));
      s4.addBikes(new DecorateurEclairage(new DecorateurSiegeEnfant(new VeloElectrique(3), 10), 10));

      // ---------------- VELOS : Station 5 ----------------
      s5.addBikes(new VeloClassique(4));
      s5.addBikes(new DecorateurEclairage(new VeloClassique(5), 10));
      s5.addBikes(new DecorateurPanier(new VeloClassique(3), 10));
      s5.addBikes(new DecorateurSiegeEnfant(new VeloClassique(2), 10));
      s5.addBikes(new DecorateurPanier(new DecorateurEclairage(new VeloClassique(1), 10), 10));
      s5.addBikes(new DecorateurEclairage(new DecorateurSiegeEnfant(new VeloClassique(1), 10), 10));

      s5.addBikes(new VeloElectrique(2));
      s5.addBikes(new DecorateurEclairage(new VeloElectrique(2), 10));
      s5.addBikes(new DecorateurPanier(new VeloElectrique(3), 10));
      s5.addBikes(new DecorateurSiegeEnfant(new VeloElectrique(3), 10));

      // ---------------- TECHNICIEN ----------------
      Technicien tech = new Technicien("TECH-1", center);
      Voleur voleur = new Voleur("1", center);
      // ---------------- SIMULATION ----------------
      for (int i = 0; i < 10; i++) {
         System.out.println("\n===== Tour " + (i + 1) + " =====\n");

         tech.actionParInterval();

         for (User user : users) {
            user.actionParInterval(center);
         }

         center.actionParInterval();
         voleur.retire_velo();
         System.out.println("Le nb de velos dans chaque stations: \n");
         System.out.println(
               s1.size() + " | " +
                     s2.size() + " | " +
                     s3.size() + " | " +
                     s4.size() + " | " +
                     s5.size());
      }
   }
}
