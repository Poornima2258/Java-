// print sum of last digits
import java.util.Scanner;
class sum_of_last_digit
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{	
	System.out.print("\t\t\t Enter n = ");
	int n = sc.nextInt();
	int last=n%10;
	while(n>10)
		n/=10;
	int sum = n + last;
	System.out.println("Result = " +sum);
	}
	
}




