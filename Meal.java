public class Meal extends MenuItem{
   
  private double price;
   
   Meal(String choice,int qty,double price){
      super(choice ,qty);
      this.price= price;
   }   
   
   
  
   
   
   @Override
   public double computePrice(int qty){

      return price * qty;
   
   }
}