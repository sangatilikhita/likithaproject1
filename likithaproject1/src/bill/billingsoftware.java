package bill;
import java.util.Scanner;
public class billingsoftware {

	


		public static void main(String[]arg ) {
			Scanner sc = new Scanner(System.in);		
			System.out.println("-------------------    WELCOME-----------------------------");
			System.out.println();
			System.out.println("Products available: ");
			System.out.println("-----------------------------------------------------------");
			System.out.println("Code   Product Name        Quantity         Price(₹)" );
			System.out.println("-----------------------------------------------------------");
			System.out.println("101       Sugar               1kg                45   ");
			System.out.println("102    Salt                1kg                20   ");
			System.out.println("103    Chocolates          10 chocolates      20   ");
			System.out.println("104    Rice                20kgs              1200 "); 
			System.out.println("105    Wheat Flour         1kg                45   ");
			System.out.println("106    Oil                 1L                 150  ");
			System.out.println("107    Shampoo             500Ml              150  ");
			System.out.println("108    Detergent soaps     200g               30   ");
			System.out.println("101    Biscuit packet      10 biscuits        25   ");
			System.out.println("110    Tea powder          1kg                550  ");
			
			System.out.println();
			System.out.println("Enter no of products you want to buy: ");
			int n = sc.nextInt();
			
		// Here we used arrays for product codes and Quantites
			int[] prodcodes = new int[n];
			int[] qty = new int[n];
			
			
			readproducts(prodcodes, qty, n);
			
			double subtotal = calsubtotal(prodcodes, qty,n);
			
			double gst = gsttot(subtotal);
			
			double discount = applydiscount(subtotal + gst);
			
			double grandTotal = (subtotal + gst) - discount;
			
			displaybill(prodcodes, qty, subtotal, gst, discount, grandTotal);
			
			
		}
		public static void readproducts(int[]prodcodes, int[]qty, int n)
		{
			Scanner sc = new Scanner(System.in);
			for(int i =0; i<prodcodes.length; i++)
			{
				System.out.println("Enter the product code from the displayed list"+(i+1)+ " ");
				prodcodes[i]= sc.nextInt();
				System.out.println("Enter quantity of the product:  ");
				qty[i]= sc.nextInt();
			}
		}
		// We used switch case here for price of the products
		public static double calsubtotal(int[] prodcodes, int[]qty, int n)
		{
			double subtotal =0;
			double price =0;
			for(int i =0; i<prodcodes.length; i++)
			{
				switch (prodcodes[i])
				{
	                case 101: 
	                	  price = 45; 
	                    break;
	                case 102: 
	                	  price = 20; 
	                	break;
	                case 103: 
	                	  price = 20; 
	                    break;
	                case 104: 
	                	  price = 1200;
	                    break;
	                case 105: 
	                	  price = 45; 
	                    break;
	                case 106: 
	                	  price = 150; 
	                    break;
	                case 107: 
	                	  price = 150; 
	                    break;
	                case 108: 
	                	  price = 30; 
	                    break;
	                case 109: 
	                	  price = 25; 
	                    break;
	                case 110: 
	                	  price = 550; 
	                    break;
	                default: System.out.println("Invalid code: " + prodcodes[i]);
	            }

	          subtotal += price * qty[i];
	       }

	         return subtotal;
		}
		public static double gsttot(double subtotal)
		{
			return subtotal*0.18;
		}
		
		public static double applydiscount(double total)
		{
			return total* 0.10;
		}
		// And finally Here We display the Bill
		public static void displaybill(int[] prodcodes, int[]qty, double subtotal, double gst, double discount, double grandtotal)
		{
			System.out.println();
			System.out.println();
			System.out.println("------------------FINAL PURCHASED BILL-----------------");
			System.out.println("-------------------------------------------------------");
			System.out.println("Product                Price          Qty        Total");
			for (int i = 0; i < prodcodes.length; i++) {
	            String product = "";
	            double price = 0;

	            switch (prodcodes[i]) {
	            case 101: product = "Sugar"; 
	            price = 45;
	            break;
	            case 102: product = "Salt";
	            price = 20;
	            break;
	            case 103: product = "Chocolates"; 
	            price = 200;
	            break;
	            case 104: product = "Rice"; 
	            price = 1200; 
	            break;
	            case 105: product = "Wheat Flour"; 
	            price = 45; 
	            break;
	            case 106: product = "Oil"; 
	            price = 150; 
	            break;
	            case 107: product = "Shampoo"; 
	            price = 150; 
	            break;
	            case 108: product = "Detergent"; 
	            price = 30; 
	            break;
	            case 109: product = "Biscuits"; 
	            price = 25; 
	            break;
	            case 110: product = "Tea Powder"; 
	            price = 550;
	            break;
	            default: product = "Invalid"; 
	            price = 0;

	            }

	            double total = price * qty[i];
	            System.out.println(product + "         " +      price + "          " +        qty[i] + "             " +     total);
	        }
			System.out.println("------------------------------------------------------");
	        System.out.println("Subtotal:                  " + subtotal);
	        System.out.println("GST (18%):                 " + gst);
	        System.out.println("Total after GST:           " + (subtotal + gst));
	        System.out.println("Festive Discount (10%):    " + discount);
	        System.out.println("------------------------------------------------------");
	        System.out.println("Grand Total:               " + grandtotal);
	        System.out.println("------------------------------------------------------");
	        System.out.println("Vist Again!");
		}
		
	}

}
