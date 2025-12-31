package decorateur;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import vehicule.velo.Velo;
import vehicule.velo.VeloClassique;
import vehicule.velo.VeloElectrique;

public class DecorateurPanierTest {

    @Test
    public void testCoutAjouteSurcout() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d = new DecorateurPanier(velo, 10);

        float resultat = d.cout();

        assertEquals(6.0f, resultat); // 5 + 1
    }

    @Test
    public void testCoutAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurPanier d = new DecorateurPanier(velo, 10);

        float resultat = d.cout();

        assertEquals(8.0f, resultat); // 7 + 1
    }

    @Test
    public void testPrixBaseDelegue() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d = new DecorateurPanier(velo, 10);

        assertEquals(5.0f, d.prixBase());
    }

    @Test
    public void testToStringAjoutPanier() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d = new DecorateurPanier(velo, 10);

        assertEquals("un velo classique avec Panier ", d.toString());
    }

    @Test
    public void testToStringAvecVeloElectrique() {
        Velo velo = new VeloElectrique(10);
        DecorateurPanier d = new DecorateurPanier(velo, 10);

        assertEquals("un velo electrique avec Panier ", d.toString());
    }

    @Test
    public void testDecorateurPanierAvecDecorateur() {
        Velo velo = new VeloClassique(10);
        DecorateurPanier d1 = new DecorateurPanier(velo, 10);
        DecorateurPanier d2 = new DecorateurPanier(d1, 10);

        assertEquals(7.0f, d2.cout()); // 5 + 1 + 1
        assertTrue(d2.toString().contains("avec Panier"));
    }
}
