public class ShipCreator{
   public static void main(String[] args){
   
      // constructors
      Ship Ship1 = new Ship();

      Ship Ship2 = new Ship("L'Orient", 65.18);

      Ship Ship3 = new Ship("HMS Victory", 850, true, 69.34, new Leader("Sir Thomas Hardy"));
      
      Ship Ship4 = new Ship("Vuutun Palaa", 203060, false, 3356.9, new Leader("Daultay Dofine"));
      
      
      // toStrings
      System.out.println(Ship1);
      System.out.println(Ship2);
      System.out.println(Ship3);
      System.out.println(Ship4);
      
      // setters
      Ship1.setShipName("ISD-1 Chimaera");
      Ship1.setNumCrew(37085);
      Ship1.setUnderway(true);
      Ship1.setShipLengthMeters(1600.52);
      Ship1.setCaptain(new Leader("Gilad Pellaeon"));
         
      // getters
      System.out.println(Ship1.getShipName());
      System.out.println(Ship1.getNumCrew());
      System.out.println(Ship1.isUnderway());
      System.out.println(Ship1.getShipLengthMeters());
      System.out.println(Ship1.getCaptain());
   }
}