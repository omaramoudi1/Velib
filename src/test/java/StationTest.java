

// import static org.junit.jupiter.api.Assertions.*;
// import org.junit.jupiter.api.Test;
// import vehicule.velo.Velo;
// import station.Station;

// class StationTest {

//     @Test
//     void testStationInitialisation() {
//         Station s = new Station(5, "Bastille");

//         assertEquals(5, s.getCapacity());
//         assertTrue(s.isEmpty());
//         assertFalse(s.isFull());
//         assertEquals(0, s.size());
//     }

//     @Test
//     void testAddBike() {
//         Station s = new Station(3, "Opera");
//         Velo v = new Velo();

//         s.addBikes(v);

//         assertEquals(1, s.size());
//         assertFalse(s.isEmpty());
//         assertFalse(s.isFull());
//     }

//     @Test
//     void testAddBikeUntilFull() {
//         Station s = new Station(2, "Lyon");
//         s.addBikes(new Velo());
//         s.addBikes(new Velo());

//         assertEquals(2, s.size());
//         assertTrue(s.isFull());
//         assertFalse(s.isEmpty());
//         assertEquals(1, s.comptFull);
//     }

//     @Test
//     void testRemoveLastBike() {
//         Station s = new Station(2, "Paris");
//         Velo v1 = new Velo();
//         Velo v2 = new Velo();

//         s.addBikes(v1);
//         s.addBikes(v2);

//         Velo removed = s.remove();

//         assertEquals(v2, removed);
//         assertEquals(1, s.size());
//         assertFalse(s.isFull());
//     }

//     @Test
//     void testRemoveSpecificBike() {
//         Station s = new Station(3, "Chatelet");
//         Velo v1 = new Velo();
//         Velo v2 = new Velo();
//         Velo v3 = new Velo();

//         s.addBikes(v1);
//         s.addBikes(v2);
//         s.addBikes(v3);

//         s.remove(v2);

//         assertEquals(2, s.size());
//         assertFalse(s.getVelos().contains(v2));
//     }

//     @Test
//     void testVerifyStatusEmpty() {
//         Station s = new Station(5, "Test");
//         s.verifyStatus(); // station déjà vide

//         assertTrue(s.isEmpty());
//         assertEquals(1, s.comptEmpty); // incrementeEmpty()
//     }

//     @Test
//     void testFullCounterResetsWhenNotFull() {
//         Station s = new Station(1, "Durand");
//         s.addBikes(new Velo());

//         assertEquals(1, s.comptFull);

//         s.remove(); // repasse non full
        

//         assertEquals(0, s.comptFull);
//     }
// }
