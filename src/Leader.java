public class Leader{
   private String leaderName;
   
   public Leader(){
      leaderName = "none";
   }
   
   public Leader(String leaderName){
      this.leaderName = leaderName;
   }
   
   public String toString(){
      return leaderName;
   }
   
}