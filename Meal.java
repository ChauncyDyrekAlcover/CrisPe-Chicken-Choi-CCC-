public class Meal extends MenuItem{
   
  private double price;
  
   
   Meal(int qty,double price){
      super(qty);
      this.price= price;
   }   
   
   
        
   
   
   @Override
   public double computePrice(int qty){
  
        return price * qty;
   
   }
}