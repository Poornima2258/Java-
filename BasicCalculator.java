import java.util.Scanner;
class BasicCalculator
{
	public static void main(String[]args)
	{
	Scanner abc=new Scanner(System.in);
	
		System.out.print("\t\t\t Enter number a:");
		int a=abc.nextInt();
		
		System.out.print("\t\t\t Enter number b:");
		int b=abc.nextInt();
		
		System.out.println("\t\t\tChoose an operation:");
        System.out.println("\t\t\t1. Addition");
        System.out.println("\t\t\t2. Subtraction");
        System.out.println("\t\t\t3. Multiplication");
        System.out.println("\t\t\t4. Division");
		
		System.out.println("\t\t\t  Enter the operation=");
		
		int operation = abc.nextInt();
		switch(operation)
		{
			case 1:
				System.out.println("Addition=" +(a+b));
				break;
			case 2:
				System.out.println("Subraction=" +(a-b));
				break;
			case 3:
				System.out.println("mul=" +(a*b));
				break;
			case 4:
				System.out.println("div=" +(a/b));
				break;
			default:
				System.out.println("Invalid");
				
				
		}
	}
				
}