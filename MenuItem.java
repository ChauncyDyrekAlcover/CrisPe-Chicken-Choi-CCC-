public abstract class MenuItem{
   
   private String choice;
   private int qty;
   
   
   MenuItem(String choice, int qty){
      this.choice= choice;
      this.qty= qty;
   }
   
   public String getChoice(){
      return choice;
   }
   public int getQty(){
      return qty;
      
   }
   
   public abstract double computePrice(int qty);
   
   
}








