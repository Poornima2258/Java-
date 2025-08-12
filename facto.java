// print factorial of number
import java.util.Scanner;
class facto
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{	
	System.out.print("\t\t\t Enter n = ");
	int n = sc.nextInt();
	int ans=1;
	
	for(int i= 2; i<n ; i++)
		{
		ans=ans*i;
		System.out.println( "Factorial of number " +ans);
		}
	
	}
}
	
	
