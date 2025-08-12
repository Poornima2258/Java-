// to find largest and smallest 
/*initially find and rempove duplicate then find smallest and largest*/

import java.util.Arrays;
class NthLargestAndSmallest
{
	public static int []solve(int[]a)
	{
		Arrays.sort(a);
		int[]b=new int[a.length];
		int x=0;
		for (int i=0;i<a.length-1 ;i++ )
		{
			if(a[i]!=a[i+1])
				b[x++]=a[i];
			
		}
		b[x++]=a[a.length-1];
		int[]res=new int[x];
		for(int i=0;i<res.length;i++)
		{
			res[i]=b[i];
		}
		return res;
	}
	public static void main(String[]args)
		{
			int[]a={8,6,8,7,4,14,13,14,25,14,25};
			System.out.println(Arrays.toString(a));
			System.out.println(FindNthLargest(a,2));
			System.out.println(FindNthSmallest(a,3));
		}
		public static int FindNthLargest(int[]a,int n)
	{
			int res[]=solve(a);
			if(n>res.length)
				return-1;
			return res[res.length-n];
	}
	public static int FindNthSmallest(int[]a,int n)
	{
			int res[]=solve(a);
			if(n>res.length)
				return-1;
			return res[n-1];
	}
}
		
			