package personne;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class VoleurTest {

    @Test
    void testVoleurCreation() {
        Voleur voleur = new Voleur("Pierre");
        assertNotNull(voleur);
    }

    @Test
    void testVoleurRetireVelo() {
        Voleur voleur = new Voleur("Pierre");
        // La méthode retire_velo() est vide, donc on vérifie juste qu'elle ne lance pas d'exception
        assertDoesNotThrow(() -> voleur.retire_velo());
    }

    @Test
    void testVoleurToString() {
        Voleur voleur = new Voleur("Pierre");
        // La méthode toString() retourne une chaîne vide selon le code
        assertEquals("", voleur.toString());
    }

    @Test
    void testVoleurNom() {
        Voleur voleur = new Voleur("Marie");
        // On peut tester indirectement via toString si nécessaire
        assertNotNull(voleur);
    }
}


