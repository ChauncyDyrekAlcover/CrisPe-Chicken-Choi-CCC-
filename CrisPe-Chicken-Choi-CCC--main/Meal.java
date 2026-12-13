public class Meal extends MenuItem implements Discountable{
   
   double price;
  
   
   Meal(int qty,double price){
      super(qty);
      this.price= price;
   }   
   
   @Override
   public double discount(){
      double discountedPrice= price;
      if(getQty() >= 3){
           price = price-5;
           
      }
       return discountedPrice;
   }

        
   
   
   @Override
   public double computePrice(int qty){
  
        return price * qty;
   
   }
}