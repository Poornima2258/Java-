import java.util.Scanner;
class prime_num
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{	
	System.out.print("\t\t\t Enter n = ");
	int n = sc.nextInt();
	
	if (n==0 || n==1)
		System.out.println("\t\t\t Neither prime nor composite");
	else
		{
		boolean is_prime=true;
		for(int i=2;i<n;i++)
			{
			if(n%i==0)
				{
				is_prime=false;
				break;
		        }
			}
			
			if(is_prime)
				System.out.println("\t\t\t is prime ");
			else
				System.out.println("\t\t\t composite ");
				
		}
		
	}
}
		
	
