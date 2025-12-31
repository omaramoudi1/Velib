package ouvrier;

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

public class OuvrierTest {

    private ControlCenter center;
    private Technicien technicien;

    @BeforeEach
    void setup() {
        center = mock(ControlCenter.class);
        technicien = new Technicien("Jean", center);
    }

    @Test
    void testTechnicienToString() {
        assertEquals("Ouvrier Jean", technicien.toString());
    }

    @Test
    void testVerifierVeloEnPanne() {
        Station station = new Station(center, 5, "Test");
        Velo v1 = new VeloClassique(2);
        Velo v2 = new VeloClassique(2);
        
        v1.incrementerLocations();
        v1.incrementerLocations();
        v2.incrementerLocations();
        v2.incrementerLocations();

        station.addBikes(v1);
        station.addBikes(v2);

        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.verifierVeloEnPanne();

        // Après verifierVeloEnPanne(), velosEtat() est appelé qui met les vélos en EN_REPARATION
        assertEquals(EtatVehicule.EN_REPARATION, v1.getEtat());
        assertEquals(EtatVehicule.EN_REPARATION, v2.getEtat());
        verify(center, atLeastOnce()).decrease_nb_bikes();
    }

    @Test
    void testVerifierVeloEnPanneNeRetirePasSiPasAssezLocations() {
        Station station = new Station(center, 5, "Test");
        Velo v1 = new VeloClassique(10);
        v1.incrementerLocations();

        station.addBikes(v1);

        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.verifierVeloEnPanne();

        assertEquals(1, station.size());
        assertTrue(station.getVelos().contains(v1));
    }

    @Test
    void testReprendreVelosOuvriers() {
        Station station = new Station(center, 5, "Test");
        Velo v1 = new VeloClassique(2);
        Velo v2 = new VeloElectrique(2);
        
        v1.incrementerLocations();
        v1.incrementerLocations();
        v2.incrementerLocations();
        v2.incrementerLocations();

        station.addBikes(v1);
        station.addBikes(v2);

        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.verifierVeloEnPanne();
        technicien.reprendre_velos_ouvriers();

        assertEquals(EtatVehicule.DISPONIBLE, v1.getEtat());
        assertEquals(EtatVehicule.DISPONIBLE, v2.getEtat());
        verify(center).ajouterVelosEnAttende(anyList());
    }

    @Test
    void testReprendreVelosOuvriersListeVide() {
        technicien.reprendre_velos_ouvriers();
        verify(center, never()).ajouterVelosEnAttende(anyList());
    }

    @Test
    void testVelosEtat() {
        Station station = new Station(center, 5, "Test");
        Velo v1 = new VeloClassique(2);
        Velo v2 = new VeloElectrique(2);
        
        v1.incrementerLocations();
        v1.incrementerLocations();
        v2.incrementerLocations();
        v2.incrementerLocations();

        station.addBikes(v1);
        station.addBikes(v2);

        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.verifierVeloEnPanne();

        assertEquals(EtatVehicule.EN_REPARATION, v1.getEtat());
        assertEquals(EtatVehicule.EN_REPARATION, v2.getEtat());
    }

    @Test
    void testActionParInterval() {
        Station station = new Station(center, 5, "Test");
        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.actionParInterval();

        verify(center, atLeastOnce()).getStations();
    }

    @Test
    void testVerifierVeloEnPanneStationVide() {
        Station station = new Station(center, 5, "Test");
        List<Station> stations = new ArrayList<>();
        stations.add(station);
        when(center.getStations()).thenReturn(stations);

        technicien.verifierVeloEnPanne();

        verify(center, never()).decrease_nb_bikes();
    }
}
