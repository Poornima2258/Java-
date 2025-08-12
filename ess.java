// read the starting and ending range and print only even numbers in the range
import java.util.Scanner;
class ess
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
			if(i%2==0)
			{
				System.out.println(i+" ");
			}
		}
		
	}
			
		
}
