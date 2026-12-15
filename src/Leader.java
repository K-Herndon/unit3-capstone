public class Leader{
   private String leaderName;
   
   public Leader(){
      leaderName = null;
   }
   
   public Leader(String leaderName){
      this.leaderName = leaderName;
   }
   
   public String toString(){
      return leaderName;
   }
   
}