import java.util.Scanner;
class Traffic_light
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{
	
	System.out.print("\t\t\t Enter the Colour = ");
	String colour = sc.next();
	
	switch(colour)
		{
		case"Red":
			System.out.println("\t\t\t STOP ");
			break;
		case"Green":
			System.out.println("\t\t\t GO ");
			break;
		case"Orange":
			System.out.println("\t\t\t GET READY ");
			break;
		}
	}
	
	
}