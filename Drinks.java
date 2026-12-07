public class Drinks extends MenuItem implements Discountable{
   
   private double Dprice;
   
   Drinks(int qty,double Dprice){
      super(qty);
      this.Dprice= Dprice;
   }   
   
   @Override
   public double discount(double Dprice){
      if(getQty() >= 3){
           Dprice = Dprice-5;
           
      }
       return Dprice;
   }
  
   
   
   @Override
   public double computePrice(int qty){

      return Dprice * qty;
   
   }
   
  

}