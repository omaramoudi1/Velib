package decorateur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class DecorateurSiegeEnfantTest {

    @Test
    public void testCoutAjouteSurcout() {
        Velo velo = new VeloClassique(10);
        DecorateurSiegeEnfant d = new DecorateurSiegeEnfant(velo, 10);

        float resultat = d.cout();

        assertEquals(7.0f, resultat); // 5 + 2
    }

    @Test
    public void testCoutAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurSiegeEnfant d = new DecorateurSiegeEnfant(velo, 10);

        float resultat = d.cout();

        assertEquals(9.0f, resultat); // 7 + 2
    }

    @Test
    public void testPrixBaseDelegue() {
        Velo velo = new VeloClassique(10);
        DecorateurSiegeEnfant d = new DecorateurSiegeEnfant(velo, 10);

        assertEquals(5.0f, d.prixBase());
    }

    @Test
    public void testToStringAjoutSiegeEnfant() {
        Velo velo = new VeloClassique(10);
        DecorateurSiegeEnfant d = new DecorateurSiegeEnfant(velo, 10);

        assertEquals("un velo classique avec Siege Enfant ", d.toString());
    }

    @Test
    public void testToStringAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurSiegeEnfant d = new DecorateurSiegeEnfant(velo, 10);

        assertEquals("un velo electrique avec Siege Enfant ", d.toString());
    }

    @Test
    public void testDecorateurSiegeEnfantAvecDecorateur() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d1 = new DecorateurPanier(velo, 10);
        DecorateurSiegeEnfant d2 = new DecorateurSiegeEnfant(d1, 10);

        assertEquals(8.0f, d2.cout()); // 5 + 1 + 2
        assertTrue(d2.toString().contains("avec Siege Enfant"));
    }

    @Test
    public void testPlusieursDecorateurs() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d1 = new DecorateurPanier(velo, 10);
        DecorateurEclairage d2 = new DecorateurEclairage(d1, 10);
        DecorateurSiegeEnfant d3 = new DecorateurSiegeEnfant(d2, 10);

        assertEquals(8.5f, d3.cout()); // 5 + 1 + 0.5 + 2
        assertTrue(d3.toString().contains("avec Siege Enfant"));
    }
}



