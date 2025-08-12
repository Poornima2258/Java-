/* read the starting and ending values range and print if 
   num%3----> print Fizz
   num%5----> print Buzz
   num%3 & 5-----> FizzBuzz  */
   
import java.util.Scanner;
class fizbuz
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{	
		System.out.print("\t\t\t Enter start num : ");
		int start_num = sc.nextInt();
		
		System.out.print("\t\t\t Enter end num : ");
		int end_num = sc.nextInt();
		
		for(int i=start_num;i<=end_num;i++)
		{
			if(i%3==0 && i%5==0)
				System.out.println("\t\t\t Fizz Buzz "+i);
			else if (i%3==0)
				System.out.println("\t\t\t Fizz "+i);
			else if(i%5==0)
				System.out.println("\t\t\t  Buzz "+i);
		}
		
	}
	
}
				
				
			
		