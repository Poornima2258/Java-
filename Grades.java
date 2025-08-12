import java.util.Scanner;
class Grades
{
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("\t\t\t Enter the Grade");	
	char Grade=sc.next().charAt(0);
	switch(Grade)
	{
		case 'A':
			System.out.println("\t\t\t Mark=100");
			break;
		case 'B':
			System.out.println("\t\t\t Mark=80");
			break;
		case 'C':
			System.out.println("\t\t\t Mark=65");
			break;
		case 'D':
			System.out.println("\t\t\t Mark=40");
			break;
	
		default :
			System.out.println("\t\t\t Invalid");
	}
	}
		
}