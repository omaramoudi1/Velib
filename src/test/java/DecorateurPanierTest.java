// import static org.junit.jupiter.api.Assertions.*;
// import static org.mockito.Mockito.*;

// import org.junit.jupiter.api.Test;
// import decorateur.DecorateurPanier;
// import vehicule.velo.Velo;

// public class DecorateurPanierTest {

//     @Test
//     public void testCoutAjouteSurcout() {

//         Velo velo = mock(Velo.class);
//         when(velo.cout()).thenReturn(10.0f);

//         DecorateurPanier d = new DecorateurPanier(velo, 1);

//         // Act
//         float resultat = d.cout();

//         // Assert
//         assertEquals(11.0f, resultat); // 10 + 1
//         verify(velo).cout(); // s'assure que le décorateur délègue
//     }

//     @Test
//     public void testPrixBaseDelegue() {
//         Velo velo = mock(Velo.class);
//         when(velo.prixBase()).thenReturn(8.0f);

//         DecorateurPanier d = new DecorateurPanier(velo, 1);

//         assertEquals(8.0f, d.prixBase());
//         verify(velo).prixBase();
//     }

//     @Test
//     public void testToStringAjoutPanier() {
//         Velo velo = mock(Velo.class);
//         when(velo.toString()).thenReturn("Vélo ");

//         DecorateurPanier d = new DecorateurPanier(velo, 1);

//         assertEquals("Vélo avec Panier ", d.toString());
//     }
// }
