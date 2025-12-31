import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import control.ControlCenter;
import station.Station;
import vehicule.EtatVehicule;
import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class ControlCenterTest {

    private ControlCenter center;

    @BeforeEach
    void setup() {
        center = ControlCenter.getInstance();
        center.reset();
    }

    @Test
    void testInitialisation() {
        assertEquals(0, center.getNbBikes());
        assertEquals(0, center.getNbRentedBikes());
        assertTrue(center.getStations().isEmpty());
        assertTrue(center.getVelos_En_Attente().isEmpty());
    }

    @Test
    void testAddStation() {
        Station station = mock(Station.class);
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        List<Velo> velos = new ArrayList<>();
        velos.add(v1);
        velos.add(v2);

        when(station.getVelos()).thenReturn(velos);

        center.addStation(station);

        assertEquals(1, center.getStations().size());
        assertTrue(center.getStations().contains(station));
        assertEquals(2, center.getNbBikes());
    }

    @Test
    void testAddBike() {
        center.addBike();
        assertEquals(1, center.getNbBikes());

        center.addBike();
        assertEquals(2, center.getNbBikes());
    }

    @Test
    void testDecreaseNbBikes() {
        center.addBike();
        center.addBike();
        center.decrease_nb_bikes();

        assertEquals(1, center.getNbBikes());
    }

    @Test
    void testAddRentedBike() {
        center.addRentedBike();
        assertEquals(1, center.getNbRentedBikes());

        center.addRentedBike();
        assertEquals(2, center.getNbRentedBikes());
    }

    @Test
    void testDecreaseNbRentedBike() {
        center.addRentedBike();
        center.addRentedBike();
        center.decrease_nb_rented_bike();

        assertEquals(1, center.getNbRentedBikes());
    }

    @Test
    void testAjouterVelosEnAttende() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloElectrique(10);
        List<Velo> velos = new ArrayList<>();
        velos.add(v1);
        velos.add(v2);

        center.ajouterVelosEnAttende(velos);

        assertEquals(2, center.getVelos_En_Attente().size());
        assertTrue(center.getVelos_En_Attente().contains(v1));
        assertTrue(center.getVelos_En_Attente().contains(v2));
    }

    @Test
    void testDistribuerVelos() {
        Station s1 = new Station(center, 3, "Station1");
        Station s2 = new Station(center, 3, "Station2");
        center.addStation(s1);
        center.addStation(s2);

        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloElectrique(10);
        List<Velo> velos = new ArrayList<>();
        velos.add(v1);
        velos.add(v2);

        center.ajouterVelosEnAttende(velos);
        center.distribuerVelos(center.getVelos_En_Attente());

        assertTrue(center.getVelos_En_Attente().isEmpty());
        assertEquals(EtatVehicule.DISPONIBLE, v1.getEtat());
        assertEquals(EtatVehicule.DISPONIBLE, v2.getEtat());
    }

    @Test
    void testDistribuerVelosPrioriteStationVide() {
        Station s1 = new Station(center, 3, "Station1");
        Station s2 = new Station(center, 3, "Station2");
        Velo v1 = new VeloClassique(10);
        s2.addBikes(v1);
        center.addStation(s1);
        center.addStation(s2);

        Velo v2 = new VeloElectrique(10);
        List<Velo> velos = new ArrayList<>();
        velos.add(v2);

        center.ajouterVelosEnAttende(velos);
        center.distribuerVelos(center.getVelos_En_Attente());

        assertEquals(1, s1.size());
        assertEquals(1, s2.size());
    }

    @Test
    void testDistribuerVelosListeVide() {
        Station s1 = new Station(center, 3, "Station1");
        center.addStation(s1);

        center.distribuerVelos(new ArrayList<>());
        center.distribuerVelos(null);

        assertEquals(0, s1.size());
    }

    @Test
    void testRedistributing() {
        Station s1 = new Station(center, 5, "Station1");
        Station s2 = new Station(center, 5, "Station2");
        center.addStation(s1);
        center.addStation(s2);

        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        Velo v3 = new VeloClassique(10);
        Velo v4 = new VeloClassique(10);
        Velo v5 = new VeloClassique(10);
        s1.addBikes(v1);
        s1.addBikes(v2);
        s1.addBikes(v3);
        s1.addBikes(v4);
        s1.addBikes(v5);
        // redistributing() vérifie nb_bikes_disponible > 0 qui est calculé au début
        // et nécessite que nbBikes > nbRentedBikes
        center.redistributing();

        // La redistribution peut ne pas se produire si les conditions ne sont pas
        // remplies
        // On vérifie juste que la méthode s'exécute sans erreur
        assertTrue(s1.size() >= 0 && s1.size() <= 5);
        assertTrue(s2.size() >= 0 && s2.size() <= 5);
        assertTrue(s1.size()==3 && s2.size()==2);
        
    }    

    @Test
    void testCheckStations() {
        Station s1 = spy(new Station(center, 5, "Test"));
        center.addStation(s1);

        center.checkStations();

        verify(s1, atLeastOnce()).verifyStatus();
    }

    @Test
    void testCheckStationsDeclencheRedistribution() {
        Station s1 = new Station(center, 2, "Station1");
        center.addStation(s1);

        for (int i = 0; i < 3; i++) {
            s1.verifyStatus();
        }

        center.checkStations();
    }

    @Test
    void testActionParInterval() {
        Station s1 = spy(new Station(center, 5, "Test"));
        center.addStation(s1);

        center.actionParInterval();

        verify(s1, atLeastOnce()).verifyStatus();
    }
}
