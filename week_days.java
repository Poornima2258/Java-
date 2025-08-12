import java.util.Scanner;
class week_days
{
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("\t\t\t Enter the Day number");	
	int Day=sc.nextInt();
	switch(Day)
	{
		case 1:
			System.out.println("\t\t\t Sunday");
			break;
		case 2:
			System.out.println("\t\t\t Monday");
			break;
		case 3:
			System.out.println("\t\t\t Tuesday");
			break;
		case 4:
			System.out.println("\t\t\t Wednesday");
			break;
		case 5:
			System.out.println("\t\t\t Thursday");
			break;
		case 6:
			System.out.println("\t\t\t Friday");
			break;
		case 7:
			System.out.println("\t\t\t Saturday");
			break;
		default :
			System.out.println("\t\t\t Invalid");
	}
	}
		
}