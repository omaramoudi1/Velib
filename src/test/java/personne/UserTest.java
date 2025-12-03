// package personne;

// import static org.mockito.Mockito.*;
// import static org.junit.jupiter.api.Assertions.*;

// import java.util.Arrays;
// import java.util.Collections;
// import java.util.List;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// import control.ControlCenter;
// import station.Station;
// import vehicule.EtatVehicule;
// import vehicule.velo.Velo;

// public class UserTest {

//     private ControlCenter center;
//     private User user;

//     @BeforeEach
//     void setup() {
//         center = mock(ControlCenter.class);
//         user = new User(100f, "Alice", center);
//     }


//     // randomNumber
//     @Test
//     void testRandomNumberValid() {
//         int r = user.randomNumber(5);
//         assertTrue(r >= 0 && r < 5);
//     }


//     // payer()
//     @Test
//     void testPayerSuffisant() {
//         user.payer(10);
//         assertEquals(90f, user.getUserBalance());
//     }

//     @Test
//     void testPayerInsuffisant() {
//         assertThrows(RuntimeException.class, () -> user.payer(200));
//     }

//     // -------------------------------------------------------------
//     // randomStation()
//     // -------------------------------------------------------------
//     @Test
//     void testRandomStation() {
//         Station s1 = mock(Station.class);
//         Station s2 = mock(Station.class);

//         when(center.getStations()).thenReturn(Arrays.asList(s1, s2));

//         Station result = user.randomStation(center);
//         assertTrue(result == s1 || result == s2);
//     }

//     @Test
//     void testRandomStationNoStations() {
//         when(center.getStations()).thenReturn(Collections.emptyList());
//         assertThrows(IllegalArgumentException.class, () -> user.randomStation(center));
//     }

//     // -------------------------------------------------------------
//     // randomVelo()
//     // -------------------------------------------------------------
//     @Test
//     void testRandomVelo() {
//         Station station = mock(Station.class);
//         Velo v1 = mock(Velo.class);
//         Velo v2 = mock(Velo.class);

//         when(station.size()).thenReturn(2);
//         when(station.getVelos()).thenReturn(Arrays.asList(v1, v2));

//         Velo result = user.randomVelo(station);
//         assertTrue(result == v1 || result == v2);
//     }

//     @Test
//     void testRandomVeloStationVide() {
//         Station station = mock(Station.class);
//         when(station.size()).thenReturn(0);

//         assertThrows(IllegalArgumentException.class, () -> user.randomVelo(station));
//     }

//     // -------------------------------------------------------------
//     // deposer_velo()
//     // -------------------------------------------------------------
//     @Test
//     void testDeposerVelo() {
//         Station station = mock(Station.class);
//         Velo velo = mock(Velo.class);

//         // On donne un vélo au User via le setter de test
//         user.setVeloForTest(velo);

//         when(center.getStations()).thenReturn(List.of(station));
//         when(station.isFull()).thenReturn(false);

//         user.deposer_velo();

//         verify(velo).setEtat(EtatVehicule.DISPONIBLE);
//         verify(velo).incrementerLocations();
//         verify(station).retourner_bike(velo);

//         // user ne doit plus avoir de vélo
//         assertThrows(Exception.class, () -> user.randomVelo(null)); // ou getUserBalance() comparé si besoin
//     }

//     // -------------------------------------------------------------
//     // retire_velo()
//     // -------------------------------------------------------------
//     @Test
//     void testRetireVeloSuccess() {
//         Station station = mock(Station.class);
//         Velo velo = mock(Velo.class);

//         when(center.getStations()).thenReturn(List.of(station));
//         when(station.size()).thenReturn(1);
//         when(station.getVelos()).thenReturn(List.of(velo));
//         when(velo.cout()).thenReturn(20f);

//         user.retire_velo();

//         verify(station).louer_velo(velo);
//         verify(velo).setEtat(EtatVehicule.EN_LOCATION);

//         assertEquals(80f, user.getUserBalance());
//     }

//     @Test
//     void testRetireVeloInsufficientFunds() {
//         Station station = mock(Station.class);
//         Velo velo = mock(Velo.class);

//         when(center.getStations()).thenReturn(List.of(station));
//         when(station.size()).thenReturn(1);
//         when(station.getVelos()).thenReturn(List.of(velo));
//         when(velo.cout()).thenReturn(200f); // trop cher

//         user.retire_velo();

//         verify(station, never()).louer_velo(any());
//     }

//     @Test
//     void testRetireVeloStationVide() {
//         Station station = mock(Station.class);

//         when(center.getStations()).thenReturn(List.of(station));
//         when(station.size()).thenReturn(0);

//         user.retire_velo();
//     }
// }
