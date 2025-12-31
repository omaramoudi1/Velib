import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import control.ControlCenter;
import station.Station;
import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

class StationTest {

    private ControlCenter center;
    private Station station;

    @BeforeEach
    void setup() {
        center = mock(ControlCenter.class);
        station = new Station(center, 5, "Bastille");
    }

    @Test
    void testStationInitialisation() {
        assertEquals(5, station.getCapacity());
        assertTrue(station.isEmpty());
        assertFalse(station.isFull());
        assertEquals(0, station.size());
        assertEquals("Station Bastille", station.toString());
    }

    @Test
    void testAddBike() {
        Velo v = new VeloClassique(10);
        station.addBikes(v);

        assertEquals(1, station.size());
        assertFalse(station.isEmpty());
        assertFalse(station.isFull());
        verify(center).addBike();
    }

    @Test
    void testAddBikeUntilFull() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        station = new Station(center, 2, "Lyon");

        station.addBikes(v1);
        station.addBikes(v2);

        assertEquals(2, station.size());
        assertTrue(station.isFull());
        assertFalse(station.isEmpty());
        assertEquals(1, station.comptFull);
    }

    @Test
    void testRemoveLastBike() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);

        station.addBikes(v1);
        station.addBikes(v2);

        Velo removed = station.remove();

        assertEquals(v2, removed);
        assertEquals(1, station.size());
        assertFalse(station.isFull());
        verify(center, times(2)).addBike();
        // remove() sans paramètre n'appelle pas decrease_nb_bikes(), seulement
        // remove(Velo) le fait
    }

    @Test
    void testRemoveSpecificBike() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        Velo v3 = new VeloClassique(10);

        station.addBikes(v1);
        station.addBikes(v2);
        station.addBikes(v3);

        station.remove(v2);

        assertEquals(2, station.size());
        assertFalse(station.getVelos().contains(v2));
        verify(center, times(3)).addBike();
        verify(center).decrease_nb_bikes();
    }

    @Test
    void testRemoveFromEmptyStation() {
        assertThrows(RuntimeException.class, () -> station.remove());
    }

    @Test
    void testRemoveNonExistentBike() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        station.addBikes(v1);

        assertThrows(IllegalArgumentException.class, () -> station.remove(v2));
    }

    @Test
    void testVerifyStatusEmpty() {
        station.verifyStatus();

        assertTrue(station.isEmpty());
        assertEquals(1, station.comptEmpty);
    }

    @Test
    void testFullCounterResetsWhenNotFull() {
        station = new Station(center, 1, "Durand");
        Velo v = new VeloClassique(10);
        station.addBikes(v);

        assertEquals(1, station.comptFull);

        station.remove();

        assertEquals(0, station.comptFull);
    }

    @Test
    void testRetournerBike() {
        Velo v = new VeloClassique(10);
        station.retourner_bike(v);

        assertEquals(1, station.size());
        assertTrue(station.getVelos().contains(v));
        verify(center).addBike();
        verify(center).decrease_nb_rented_bike();
    }

    @Test
    void testLouerVelo() {
        Velo v = new VeloClassique(10);
        station.addBikes(v);
        station.louer_velo(v);

        assertEquals(0, station.size());
        assertFalse(station.getVelos().contains(v));
        verify(center).addRentedBike();
    }

    @Test
    void testIncrementVol() {
        Velo v = new VeloClassique(10);
        station.addBikes(v);
        // Test que incrementVol() ne lance pas d'exception quand size == 1
        assertDoesNotThrow(() -> station.incrementVol());
    }

    @Test
    void testIncrementVolOnlyWhenSizeIsOne() {
        Velo v1 = new VeloClassique(10);
        Velo v2 = new VeloClassique(10);
        station.addBikes(v1);
        station.addBikes(v2);
        // Test que incrementVol() ne lance pas d'exception quand size != 1
        assertDoesNotThrow(() -> station.incrementVol());
    }

    @Test
    void testSetEmptyAndSetFull() {
        station.setEmpty(false);
        assertFalse(station.isEmpty());

        station.setFull(true);
        assertTrue(station.isFull());
    }
}
