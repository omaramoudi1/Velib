package ouvrier;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import control.ControlCenter;
import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class OuvrierTest {

    private ControlCenter center;
    private Technicien technicien;

    @BeforeEach
    void setup() {
        center = ControlCenter.getInstance();

        // Singleton => on nettoie l'état entre les tests
        center.getStations().clear();
        center.getVelos_En_Attente().clear();

        technicien = new Technicien("Jean", center);
    }

    @Test
    void testTechnicienToString() {
        // adapte si ton Technicien.toString() retourne exactement autre chose
        assertTrue(technicien.toString().contains("Jean"));
    }

    @Test
    void testVerifierVeloEnPanne_RetireVelosEtMetEnReparation() {
        Station st = new Station(center, 5, "S1");
        center.addStation(st);

        Velo v1 = new VeloClassique(2);
        Velo v2 = new VeloElectrique(2);

        // On les met "cassés"
        v1.incrementerLocations();
        v1.incrementerLocations();
        v2.incrementerLocations();
        v2.incrementerLocations();

        st.addBikes(v1);
        st.addBikes(v2);

        int nbAvant = center.getNbBikes();
        assertEquals(2, st.size());

        technicien.verifierVeloEnPanne();

        // Les vélos doivent être retirés de la station
        assertEquals(0, st.size());

        // Etat final après velosEtat() => EN_REPARATION
        assertEquals(EtatVehicule.EN_REPARATION, v1.getEtat());
        assertEquals(EtatVehicule.EN_REPARATION, v2.getEtat());

        // nbBikes doit diminuer de 2
        assertEquals(nbAvant - 2, center.getNbBikes());
    }

    @Test
    void testVerifierVeloEnPanne_NeRetirePasSiPasAssezLocations() {
        Station st = new Station(center, 5, "S1");
        center.addStation(st);

        Velo v = new VeloClassique(10);
        v.incrementerLocations(); // pas assez (1 < 10)

        st.addBikes(v);

        int nbAvant = center.getNbBikes();

        technicien.verifierVeloEnPanne();

        assertEquals(1, st.size());
        assertSame(v, st.getVelos().get(0));
        assertEquals(nbAvant, center.getNbBikes());
    }

    @Test
    void testReprendreVelosOuvriers_RedistribueEtMetDisponible() {
        Station s1 = new Station(center, 5, "S1");
        Station s2 = new Station(center, 5, "S2");
        center.addStation(s1);
        center.addStation(s2);

        // s1 a déjà 2 vélos, s2 vide => min = s2
        s1.addBikes(new VeloClassique(10));
        s1.addBikes(new VeloClassique(10));

        Velo panne1 = new VeloClassique(2);
        Velo panne2 = new VeloElectrique(2);

        panne1.incrementerLocations();
        panne1.incrementerLocations();
        panne2.incrementerLocations();
        panne2.incrementerLocations();

        // On les met dans s1 puis on les "casse"
        s1.addBikes(panne1);
        s1.addBikes(panne2);

        int nbAvant = center.getNbBikes();

        technicien.verifierVeloEnPanne();      // retire panne1/panne2 vers "velos" de l'ouvrier (EN_REPARATION)
        assertEquals(EtatVehicule.EN_REPARATION, panne1.getEtat());
        assertEquals(EtatVehicule.EN_REPARATION, panne2.getEtat());

        technicien.reprendre_velos_ouvriers(); // redistribue vers station min (s2 en priorité)

        // Ils doivent redevenir DISPONIBLE
        assertEquals(EtatVehicule.DISPONIBLE, panne1.getEtat());
        assertEquals(EtatVehicule.DISPONIBLE, panne2.getEtat());

        // Ils doivent être ajoutés quelque part (souvent s2 car plus vide)
        assertTrue(s1.getVelos().contains(panne1) || s2.getVelos().contains(panne1));
        assertTrue(s1.getVelos().contains(panne2) || s2.getVelos().contains(panne2));

        // nbBikes : -2 pendant panne +2 pendant reprise => revient à nbAvant
        assertEquals(nbAvant, center.getNbBikes());
    }

    @Test
    void testReprendreVelosOuvriers_ListeVide_NeChangeRien() {
        Station st = new Station(center, 5, "S1");
        center.addStation(st);

        int nbAvant = center.getNbBikes();
        int sizeAvant = st.size();

        technicien.reprendre_velos_ouvriers();

        assertEquals(nbAvant, center.getNbBikes());
        assertEquals(sizeAvant, st.size());
    }

    @Test
    void testActionParInterval_EnchaineReprisePuisVerification() {
        Station st = new Station(center, 5, "S1");
        center.addStation(st);

        Velo v = new VeloClassique(1);
        v.incrementerLocations(); // >= 1 => panne
        st.addBikes(v);

        assertEquals(1, st.size());

        technicien.actionParInterval();

        // Après actionParInterval():
        // - reprendre_velos_ouvriers() n'avait rien au début
        // - verifierVeloEnPanne() retire le vélo => station vide
        assertEquals(0, st.size());
        assertEquals(EtatVehicule.EN_REPARATION, v.getEtat());
    }
}
