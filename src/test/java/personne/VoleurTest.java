package personne;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import control.ControlCenter;
import station.Station;
import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;

public class VoleurTest {

    private ControlCenter center;

    // Voleur déterministe : pas de hasard, il vole toujours quand il essaie
    static class VoleurDeterministe extends Voleur {
        public VoleurDeterministe(String nom, ControlCenter center) {
            super(nom, center);
        }

        @Override
        public void essayer_voler(Station st) {
            // au lieu de Random, on vole à coup sûr
            vol(st);
        }
    }

    // Station de test : permet de contrôler comptVol sans Mockito
    static class StationTest extends Station {
        private final int comptVolForce;

        public StationTest(ControlCenter center, int capacity, String name, int comptVolForce) {
            super(center, capacity, name);
            this.comptVolForce = comptVolForce;
        }

        @Override
        public int getComptVol() {
            return comptVolForce;
        }
    }

    @BeforeEach
    void setup() {
        center = ControlCenter.getInstance();
        // nettoyage minimal (singleton)
        center.getStations().clear();
        center.getVelos_En_Attente().clear();
    }

    @Test
    void testToString() {
        Voleur v = new Voleur("Bob", center);
        assertEquals("Le Voleur Bob", v.toString());
    }

    @Test
    void testVol_RetireUnVeloEtDecrementeNbBikes() {
        Station st = new Station(center, 5, "S1");
        center.addStation(st);

        Velo velo = new VeloClassique(10);
        st.addBikes(velo);

        int nbAvant = center.getNbBikes();
        assertEquals(1, st.getVelos().size());

        Voleur v = new Voleur("Bob", center);
        v.vol(st);

        assertEquals(0, st.getVelos().size(), "Le vélo doit être supprimé de la station");
        assertEquals(nbAvant - 1, center.getNbBikes(), "nbBikes doit diminuer de 1 après vol");
    }

    @Test
    void testRetireVelo_DeclencheVol_SiComptVolSup2_EtUnSeulVelo() {
        // comptVol forcé à 3 -> condition ok
        StationTest st = new StationTest(center, 5, "S2", 3);
        center.addStation(st);

        st.addBikes(new VeloClassique(10)); // exactement 1 vélo
        assertEquals(1, st.getVelos().size());

        int nbAvant = center.getNbBikes();

        VoleurDeterministe v = new VoleurDeterministe("Det", center);
        v.retire_velo();

        assertEquals(0, st.getVelos().size(), "Le vélo doit être volé");
        assertEquals(nbAvant - 1, center.getNbBikes(), "nbBikes doit diminuer de 1");
    }

    @Test
    void testRetireVelo_NeFaitRien_SiComptVolPasAssezGrand() {
        // comptVol forcé à 2 -> condition FAIL (il faut > 2)
        StationTest st = new StationTest(center, 5, "S3", 2);
        center.addStation(st);

        st.addBikes(new VeloClassique(10)); // 1 vélo
        assertEquals(1, st.getVelos().size());

        int nbAvant = center.getNbBikes();

        VoleurDeterministe v = new VoleurDeterministe("Det", center);
        v.retire_velo();

        assertEquals(1, st.getVelos().size(), "Aucun vol ne doit avoir lieu");
        assertEquals(nbAvant, center.getNbBikes(), "nbBikes ne doit pas changer");
    }

    @Test
    void testRetireVelo_NeFaitRien_SiPasExactementUnVelo() {
        // comptVol ok, mais 2 vélos -> condition FAIL (il faut size == 1)
        StationTest st = new StationTest(center, 5, "S4", 3);
        center.addStation(st);

        st.addBikes(new VeloClassique(10));
        st.addBikes(new VeloClassique(10));
        assertEquals(2, st.getVelos().size());

        int nbAvant = center.getNbBikes();

        VoleurDeterministe v = new VoleurDeterministe("Det", center);
        v.retire_velo();

        assertEquals(2, st.getVelos().size(), "Aucun vol ne doit avoir lieu");
        assertEquals(nbAvant, center.getNbBikes(), "nbBikes ne doit pas changer");
    }
}

