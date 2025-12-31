package personne;

import java.util.Random;

import control.ControlCenter;
import station.Station;
import vehicule.velo.Velo;

public class Voleur extends Personne {
private ControlCenter center;
    public Voleur(String nom,ControlCenter center) {
        super(nom);
        this.center=center;
    }

    @Override
    public void retire_velo() {
        for (Station st : center.getStations()){
            if(st.getComptVol() > 2 && st.getVelos().size() == 1){
                essayer_voler(st);
            }
        }
    }
public void essayer_voler(Station st){
 Random random = new Random();
            int chance = random.nextInt(2);
            if (chance == 1) {
            vol(st);
            }
}

    public void vol(Station st) {

                Velo velo = st.getVelos().remove(0);
                System.out.println(toString() + "a vole " + velo.toString() + " de la " + st.toString() + "\n");
                center.decrease_nb_bikes();
                st.verifyStatus();
            }

    @Override
    public String toString() {
        return "Le Voleur " + this.nom;
    }

}
