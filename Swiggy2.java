import java.util.Scanner;
class Swiggy2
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
					break;
			case 2:
				System.out.println("\t\t\t A2B");
				System.out.println("\t\t\t 1. Idli\n \t\t\t 2. Dosa\n \t\t\t 3 Pongal");
				System.out.print("\t\t\t Choose your item: ");
                int itemChoice1 = sc.nextInt();
				System.out.print("\t\t\t ---------------");
	
				
				switch (itemChoice1) 
					{
                    case 1:
                        System.out.println("\t\t\t Idli");
						price=60;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
						break;
                    case 2:
                        System.out.println("\t\t\t Dosa");
						price=90;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                        
                        break;
                    case 3:
                        System.out.println("\t\t\t Pongal");
						price=100;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                       
                        break;
						
                    default:
                        System.out.println("Invalid item.");
						break;
                     
					}
					break;
			case 3:
					System.out.println("\t\t\t Palmshore");
				System.out.println("\t\t\t 1. Mutton Pepper Masala\n \t\t\t 2. Butter Chicken\n \t\t\t 3 Mandi Biriyani");
				System.out.print("\t\t\t Choose your item: ");
                int itemChoice2 = sc.nextInt();
				System.out.print("\t\t\t ---------------");
	
				
				switch (itemChoice2) 
					{
                    case 1:
                        System.out.println("\t\t\t Mutton Pepper Masala");
						price=350;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
						break;
                    case 2:
                        System.out.println("\t\t\t Butter Chicken");
						price=280;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                        
                        break;
                    case 3:
                        System.out.println("\t\t\t Mandi Biriyani");
						price=499;
						System.out.println("\t\t\t Price="+price );
						System.out.print("\t\t\t Enter Quantity= ");
						Quantity = sc.nextInt();
                       
                        break;
						
                    default:
                        System.out.println("Invalid item.");
						break;
                     
					}
			}
				
	
					
			
				System.out.print("\t\t\t Total Bill ");
				Total_bill = (Quantity*price);
				System.out.println("\t\t\t Total_bill="+Total_bill);
				
				System.out.print("Enter the bill amount to proceed: ");
				int enteredAmount = sc.nextInt();

				if (enteredAmount != Total_bill) 
					{
				System.out.println("Order Failed. Entered amount does not match.");
				return;
					}
		
		
		
				System.out.println("Select Payment Method:");
				System.out.println("1. GPay");
				System.out.println("2. PhonePe");
				int payment = sc.nextInt();
				if (payment == 1) 
					{
				System.out.println("Processing payment through GPay...");
					} 
				else if (payment == 2) 
					{
				System.out.println("Processing payment through PhonePe...");
					} 
				else 
					{
				System.out.println("Invalid payment method.");
				return;
					}
					
				int otp = (int)(Math.random()*9999+9999);// 4-digit OTP
				System.out.println("Generated OTP: " + otp); // In real app, this is sent via SMS

				System.out.print("Enter OTP to confirm order: ");
				int enteredOtp = sc.nextInt();

				if (enteredOtp == otp) 
					{
				System.out.println("OTP Verified.");
				System.out.println("Order Confirmed! Thank you for ordering.");
					} 
				else 
					{
				System.out.println("Wrong OTP. Order Failed.");
					}
					
			
				
	}
}