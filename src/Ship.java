public class Ship{

   // instance variables
   private String shipName;
   private int numCrew;
   private boolean underway;
   private double shipLengthMeters;
   private Leader captain;
   private static int numShips;
   
   //constructors
   public Ship (){
      shipName = null;
      numCrew = 0;
      underway = false;
      shipLengthMeters = 0.0;
      captain = new Leader();
      numShips++;
   }
   
   public Ship (String shipName, int numCrew, boolean underway, double shipLengthMeters, Leader captain){
      this.shipName = shipName;
      this.numCrew = numCrew;
      this.underway = underway;
      this.shipLengthMeters = shipLengthMeters;
      this.captain = captain;
      numShips++;
   }
   
   public Ship (String shipName, double shipLengthMeters){
      this.shipName = shipName;
      this.shipLengthMeters = shipLengthMeters;
      captain = new Leader();
      numShips++;
   }
   
   //methods
   //getters
   public String getShipName(){
      return shipName;
   }
   
   public int getNumCrew(){
      return numCrew;
   }
   
   public boolean isUnderway(){
      return underway;
   }
   
   public double getShipLengthMeters(){
      return shipLengthMeters;
   }
   
   public Leader getCaptain(){
      //return captain.getLeaderName();
      return captain;
   }
   
   // setters
   public void setShipName(String newShipName){
      shipName = newShipName;
   }
   
   public void setNumCrew(int newNumCrew){
      numCrew = newNumCrew;
   }
   
   public void setUnderway(boolean underway){
      this.underway = underway;
   }
   
   public void setShipLengthMeters(double newShipLength){
      shipLengthMeters = newShipLength;
   }
   
   public void setCaptain(Leader newCaptain){
      captain = newCaptain;
   }
   // to string
   public String toString(){
      return "Ship: " + shipName +"\nNumber of Crew Members: " + numCrew + 
               "\nUnderway: " + underway +
               "\nShip Length: " + shipLengthMeters + " meters"+
               "\nCaptain: " + captain + "\n";
               
               
   }

}