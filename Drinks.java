public class Drinks extends MenuItem implements Discountable{
   
   private double Dprice;
   
   Drinks(int qty,double Dprice){
      super(qty);
      this.Dprice= Dprice;
   }   
   
   
  
   
   
   @Override
   public double computePrice(int qty){

      return Dprice * qty;
   
   }
   
   @Override
   public double discount(){
      return discount();
   }



}