import java.util.Arrays;
class Arrange_0s_1s
{
	public static void Arrange_0s_1s(int[]a)
	{
		int l=0,r=a.length-1;
		while(l<r)
		{
			if(a[l]==0 && a[r]==1)
			{
				//swap
				
			int temp =a[l];
				a[l]=a[r];
				a[r]= temp;
				l++;
				r--;
			}
		}
		if(a[l]==0)
			l++;
		if(a[r]==1)
			r--;
	}

public static void main (String[]args)
{
int[]a={0,1,1,1,1,0};
System.out.println(Arrays.toString(a));
Arrange_0s_1s(a);
System.out.println(Arrays.toString(a));
}
}

			
				
				
