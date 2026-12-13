public class Drinks extends MenuItem implements Discountable{
   
   double Dprice;
   
   Drinks(int qty,double Dprice){
      super(qty);
      this.Dprice= Dprice;
   }   
   
   @Override
   public double discount(){
      double discountedPrice= Dprice;
     
      if(getQty() >= 3){
           Dprice = Dprice-5;
           
      }
       return discountedPrice;
   }
  
   
   
   @Override
   public double computePrice(int qty){

      return Dprice * qty;
   
   }
   
  

}