import java.util.Scanner;

public class OrderingApp{
   
   public static void main(String[] args){
   
   Scanner in= new Scanner(System.in);
   
   String[] codes= {"c1","c1s",
                    "c2","c2s"};
   
   String[] meals= {"1pc-Chicken","1pc-Chicken-Spicy",
                    "4pcs-Chicken","4pcs-Chicken-Spicy"};
   
   double[] price={60.0 , 60.0,
                   220.0 , 220};
   System.out.println("                 WELCOME TO\n"+
                      "       <<<<< CriPe Chicken Choi  >>>>>\n");
   System.out.println("            <<===== MENU =====>>\n");
   System.out.println("                Chicken Meals");
   for(int i= 0; i< codes.length; i++){
           System.out.print("| "+codes[i]+ ": "+ meals[i] + "-"+ price[i]+"\t");
     
      if(i == 1){
         System.out.println();
   
      }
   }
   
   do{
      System.out.println("\nEnter a Meal code: ");
      String choice = in.nextLine();
      System.out.println("Enter quantity: ");
      int qty = in.nextInt();
      
      for(int i=0; i < codes.length; i++){
         if(choice.equalsIgnoreCase(codes[i])){
            System.out.println( "Purchased: "+codes[i]+"-"+meals[i]);
            System.out.println("Price: "+price[i]);
           
            Meal order = new Meal(choice,qty,price[i]);
            System.out.println("Total: "+order.computePrice(qty));
            
         }
      }
               
   }while(true);
   
   
   

   
   
   
   }
}