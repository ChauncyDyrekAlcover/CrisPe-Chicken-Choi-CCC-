public abstract class MenuItem{
   
   private int qty;
   
   
   MenuItem(int qty){
    
      this.qty= qty;
      
   }
   
     public int getQty(){
      return qty;
      
   }
   
   public abstract double computePrice(int qty);
   
   
}








