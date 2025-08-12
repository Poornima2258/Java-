import java.util.Scanner;
class count_num
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
		
	System.out.print("\t\t\t Enter the number : ");
	int number = sc.nextInt();
	
	int count=0;
	
	while(number>0)
	{
	number = number/10;
	count++;
	}
	System.out.println("\t\t\t Total Digit :"+count);
	}
		
}