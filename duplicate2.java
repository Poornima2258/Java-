/* to remove the duplicates and adding last element explicitly by sorting
input----> 8,1,3,8,1,2,4,2,7
output----> 1,2,3,4,7,8
*/
/* initially a array size of input array size will be created
then explicitly we need to add the last element 
then need to remove the empty array elements(0)s */

import java.util.Arrays;
class duplicate2
{
	public static int[]solve(int[]a)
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
			int[]a={8,1,3,8,1,2,4,2,7};
			System.out.println(Arrays.toString(a));
			int[]res= solve(a);
			System.out.println(Arrays.toString(res));
			
		
		
		}
	
}
