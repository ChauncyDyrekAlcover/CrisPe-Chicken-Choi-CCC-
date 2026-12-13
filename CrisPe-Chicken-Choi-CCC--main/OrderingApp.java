import java.util.Scanner;
import java.util.Arrays;
public class OrderingApp{
   
   public static void main(String[] args){
   
   Scanner in= new Scanner(System.in);
   
   String[] codes= {"c1" , "c1s",
                    "c2" , "c2s"};
                       
   String[] meals= {"1pc-Chicken" , "1pc-Chicken-Spicy",
                    "4pcs-Chicken" , "4pcs-Chicken-Spicy"};
   
   double[] price={60.0 , 60.0,
                   220.0 , 220};
                   
    String[] Dcodes= {"d1","d2",
                      "d3","d4"};
                      
    String[] Drinks= {"Coke" , "Sprite",
                      "Nestea" , "3Seasons"};
                      
    double[] Dprice= {20.0 , 20.0,
                      20.0 , 30.0};
   int[] mealStock = {
                      50, 50,
                      30, 30
                              };
                     
   int[] drinkStock = {
                      100, 100,
                      100, 100
                                 };
                                  
                   
                   
                   
   System.out.println("                 WELCOME TO\n"+
                      "       <<<<< CrisPe Chicken Choi  >>>>>\n");
   System.out.println("            <<===== MENU =====>>\n");
   System.out.println("                Chicken Meals");
   for(int i= 0; i< codes.length; i++){
      System.out.print("| "+codes[i]+ ": "+ meals[i] + "-"+ price[i]+"|\t");
     
      if(i == 1){
         System.out.println();
   
      }
   }
   System.out.println("\n                 Drinks");
   for(int j= 0; j< Dcodes.length; j++){
        System.out.print("| "+Dcodes[j]+ ": "+Drinks[j]+"-"+Dprice[j]+"|\t");
        
        if(j==1){
            System.out.println();           
      }
   }
   
   System.out.println("\n===== REMAINING STOCK =====");

      for(int i = 0; i < meals.length; i++){
          System.out.println(meals[i] + ": " + mealStock[i]);
      }
      
      for(int j = 0; j < Drinks.length; j++){
          System.out.println(Drinks[j] + ": " + drinkStock[j]);
      }
         
   
   do{
             System.out.println("                Chicken Meals");
                  for(int i= 0; i< codes.length; i++){
                     System.out.print("| "+codes[i]+ ": "+ meals[i] + "-"+ price[i]+"|\t");
                    
                     if(i == 1){
                        System.out.println();
                  
                     }
                  }

            System.out.println("\nEnter a Meal code: ");
            String choice1 = in.nextLine();
            
          
            boolean found = false;
            for(int i = 0; i < codes.length; i++){
                if(choice1.equalsIgnoreCase(codes[i])){
                    found = true;
                    break;
                }
            }
            
            if(!found){
                System.out.println("Invalid meal code!");
                continue;
            }
            
            System.out.println("Enter quantity: ");
            
            if(!in.hasNextInt()){
                System.out.println("Invalid quantity! Enter a number.");
                in.nextLine();
                continue;
            }
            
            int qty = in.nextInt();
            in.nextLine();
            
            double MealTotal = 0;
            
            for(int i = 0; i < codes.length; i++){
                if(choice1.equalsIgnoreCase(codes[i])){
            
                    if(qty > 0 && qty <= mealStock[i]){
            
                        mealStock[i] -= qty;
            
                        System.out.println("Purchased Meal: "+codes[i]+"-"+meals[i]);
                        System.out.println("Quantity: "+qty);
                        
                        if(qty >=3){
                           Discountable Mdis= new Meal(qty,price[i]);
                           System.out.println("Price: "+Mdis.discount());
   
                           MealTotal = Mdis.discount()*qty;
                           System.out.println("Discounted Total: " + MealTotal);
                        }
                        else if(qty < 3){
                             Meal order = new Meal(qty,price[i]);
                             MealTotal = order.computePrice(qty);
                              System.out.println("Price: "+price[i]);
         
                              System.out.println("Total: "+order.computePrice(qty));
                              System.out.println("Stock: "+Arrays.toString(mealStock));
         
                           
                        
                        }
                        
                        
                                               
            
                      }
                        

                      else {
                        System.out.println("Invalid quantity or insufficient stock!");
                        System.out.println("Available stock: " + mealStock[i]);
                    }
                 }
            }
            
                         
  
              
               System.out.println("Do you want drinks? Enter Y/N: ");
               String Dchoice = in.nextLine();
               
               double DrinkTotal = 0;
               
               if (Dchoice.equalsIgnoreCase("Y")) {
               
                   System.out.println("\n                 Drinks");
                        for(int j= 0; j< Dcodes.length; j++){
                             System.out.print("| "+Dcodes[j]+ ": "+Drinks[j]+"-"+Dprice[j]+"\t");
                             
                             if(j==1){
                                 System.out.println();           
                           }
                        }

               
                   System.out.println("\nPick a drink: ");
                   String choice2 = in.nextLine();
               
                   boolean found2 = false;
               
                   for (int j = 0; j < Dcodes.length; j++) {
                       if (choice2.equalsIgnoreCase(Dcodes[j])) {
                           found2 = true;
                           break;
                       }
                   }
               
                   if (!found2) {
                       System.out.println("Invalid drink code!");
                       continue;
                   }
               
                   System.out.println("Enter quantity: ");
               
                   if (!in.hasNextInt()) {
                       System.out.println("Invalid quantity! Enter a number.");
                       in.nextLine();
                       continue;
                   }
               
                   qty = in.nextInt();
                   in.nextLine();
               
                   for (int j = 0; j < Dcodes.length; j++) {
               
                       if (choice2.equalsIgnoreCase(Dcodes[j])) {
               
                           if (qty > 0 && qty <= drinkStock[j]) {
               
                               drinkStock[j] -= qty;
               
                               System.out.println("Purchased Drink: "
                                   + Dcodes[j] + "-" + Drinks[j]);
               
                               System.out.println("Quantity: " + qty);
               
                               if (qty >= 3) {
               
                                   Discountable dis = new Drinks(qty, Dprice[j]);
               
                                   System.out.println("Price: " + dis.discount());
               
                                   DrinkTotal = dis.discount() * qty;
               
                                   System.out.println("Discounted Total: " + DrinkTotal);
               
                               } else if (qty < 3) {
               
                                   Drinks Dorder = new Drinks(qty, Dprice[j]);
               
                                   DrinkTotal = Dorder.computePrice(qty);
               
                                   System.out.println("Price: " + Dprice[j]);
               
                                   System.out.println("Total: " + Dorder.computePrice(qty));
               
                                   System.out.println("Stock: "
                                       + Arrays.toString(drinkStock));
                               }
               
                           } else {
               
                               System.out.println("Invalid quantity or insufficient stock!");
                               System.out.println("Available stock: " + drinkStock[j]);
                           }
               
                           break;
                           
                       }
                   }
               
               } else if (Dchoice.equalsIgnoreCase("N")) {
               
                   System.out.println("No drinks ordered.");
               
               } else {
               
                   System.out.println("Invalid input. Please try again!");
                   continue;
               }
               
               double grandTotal = DrinkTotal + MealTotal;
               
               System.out.println("\nGrand Total: " + grandTotal);
               
                 
        }while(true);
   
   
   
  } 
}