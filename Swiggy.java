import java.util.Scanner;
class Swiggy
{
	public static void main(String[]args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("Welcome to Swiggy");
	System.out.println("\t\t\t-----------------");
	System.out.println("\t\t\t List of Restaurants");
	System.out.println("\t\t\t Buhari");
	System.out.println("\t\t\t A2B");
	System.out.println("\t\t\t Palmshore");
	
	System.out.println("\t\t\t  Enter the Restaurant=");
		
		int Restaurant = sc.nextInt();
		int price=0;
		int Quantity=0;
		int Total_bill;
		switch(Restaurant)
			{
			case 1:
				System.out.println("\t\t\t Buhari");
				System.out.println("\t\t\t 1. Biriyani\n \t\t\t 2. 65\n \t\t\t 3 Tandoori");
				System.out.print("\t\t\t Choose your item: ");
                int itemChoice = sc.nextInt();
				System.out.print("\t\t\t ---------------");
	
				
				switch (itemChoice) 
					{
                    case 1:
                        System.out.println("\t\t\t Biryani");
						price=250;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
						break;
                    case 2:
                        System.out.println("\t\t\t 65");
						price=190;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                        
                        break;
                    case 3:
                        System.out.println("\t\t\t Tandoori");
						price=200;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                       
                        break;
						
                    default:
                        System.out.println("Invalid item.");
						break;
                     
					}
				System.out.print("\t\t\t Total Bill ");
				Total_bill = (Quantity*price);
				System.out.println(Total_bill);
                break;
				
				default:
                System.out.println("\t\t\t Invalid restaurant choice.");
			}
			
				
	}
	
}