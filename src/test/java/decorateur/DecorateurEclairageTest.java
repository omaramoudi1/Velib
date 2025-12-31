package decorateur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class DecorateurEclairageTest {

    @Test
    public void testCoutAjouteSurcout() {
        Velo velo = new VeloClassique(10);
        DecorateurEclairage d = new DecorateurEclairage(velo, 10);

        float resultat = d.cout();

        assertEquals(5.5f, resultat); // 5 + 0.5
    }

    @Test
    public void testCoutAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurEclairage d = new DecorateurEclairage(velo, 10);

        float resultat = d.cout();

        assertEquals(7.5f, resultat); // 7 + 0.5
    }

    @Test
    public void testPrixBaseDelegue() {
        Velo velo = new VeloClassique(10);
        DecorateurEclairage d = new DecorateurEclairage(velo, 10);

        assertEquals(5.0f, d.prixBase());
    }

    @Test
    public void testToStringAjoutEclairage() {
        Velo velo = new VeloClassique(10);
        DecorateurEclairage d = new DecorateurEclairage(velo, 10);

        assertEquals("un velo classique avec Eclairage ", d.toString());
    }

    @Test
    public void testToStringAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurEclairage d = new DecorateurEclairage(velo, 10);

        assertEquals("un velo electrique avec Eclairage ", d.toString());
    }

    @Test
    public void testDecorateurEclairageAvecDecorateur() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d1 = new DecorateurPanier(velo, 10);
        DecorateurEclairage d2 = new DecorateurEclairage(d1, 10);

        assertEquals(6.5f, d2.cout()); // 5 + 1 + 0.5
        assertTrue(d2.toString().contains("avec Eclairage"));
    }
}



