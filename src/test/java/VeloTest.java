import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import vehicule.EtatVehicule;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class VeloTest {

    @Test
    void testVeloClassiquePrixBase() {
        VeloClassique velo = new VeloClassique(10);
        assertEquals(5.0f, velo.cout());
    }

    @Test
    void testVeloClassiqueToString() {
        VeloClassique velo = new VeloClassique(10);
        assertEquals("un velo classique ", velo.toString());
    }

    @Test
    void testVeloClassiqueEtatInitial() {
        VeloClassique velo = new VeloClassique(10);
        assertEquals(EtatVehicule.DISPONIBLE, velo.getEtat());
    }

    @Test
    void testVeloClassiqueCompteurLocations() {
        VeloClassique velo = new VeloClassique(10);
        assertEquals(0, velo.getCompteurLocations());
        velo.incrementerLocations();
        assertEquals(1, velo.getCompteurLocations());
    }

    @Test
    void testVeloClassiqueNbLocations() {
        VeloClassique velo = new VeloClassique(15);
        assertEquals(15, velo.getnb_location());
    }

    @Test
    void testVeloElectriquePrixBase() {
        VeloElectrique velo = new VeloElectrique(10);
        assertEquals(7.0f, velo.cout());
    }

    @Test
    void testVeloElectriqueToString() {
        VeloElectrique velo = new VeloElectrique(10);
        assertEquals("un velo electrique ", velo.toString());
    }

    @Test
    void testVeloElectriqueEtatInitial() {
        VeloElectrique velo = new VeloElectrique(10);
        assertEquals(EtatVehicule.DISPONIBLE, velo.getEtat());
    }

    @Test
    void testVeloElectriqueCompteurLocations() {
        VeloElectrique velo = new VeloElectrique(10);
        assertEquals(0, velo.getCompteurLocations());
        velo.incrementerLocations();
        assertEquals(1, velo.getCompteurLocations());
    }

    @Test
    void testVeloElectriqueNbLocations() {
        VeloElectrique velo = new VeloElectrique(20);
        assertEquals(20, velo.getnb_location());
    }

    @Test
    void testVeloSetEtat() {
        VeloClassique velo = new VeloClassique(10);
        velo.setEtat(EtatVehicule.EN_LOCATION);
        assertEquals(EtatVehicule.EN_LOCATION, velo.getEtat());
        velo.setEtat(EtatVehicule.HORS_SERVICE);
        assertEquals(EtatVehicule.HORS_SERVICE, velo.getEtat());
    }
}
