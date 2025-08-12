import java.util.Scanner;
class perfect_num
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{	
	System.out.print("\t\t\t Enter n = ");
	int n = sc.nextInt();
	int sum=0;
	for (int i=1; i<=n/2; i++)
	{
		if(n%i==0)
		{
			System.out.println(i+ " ");
			sum=sum+i;
		}
	}
	if(n==sum)
		System.out.println("\t\t\t Perfect num ");
	else
		System.out.println("\t\t\t  not Perfect num ");
		
	}
}