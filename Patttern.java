// to print square block pattern
/*class Patttern
{
	public static void main(String[] args)
	{    
	int n=5;
	for (int i=0;i<n;i++)
	{
		for(int j=0;j<n;j++)
		{
		if (true)
		 System.out.print("* ");
		else
		  System.out.print("  ");
		}
		System.out.println();
	}
	
	}

}*/

// to print letter X

/*class Patttern
{
	public static void main(String[] args)
	{    
	int n=5;
	for (int i=0;i<n;i++)
	{
		for(int j=0;j<n;j++)
		{
		if (i+j==n-1 || i==j)
		 System.out.print("* ");
		else
		  System.out.print("  ");
		}
		System.out.println();
	}
	
	}

}*/

// to print square hollow box
/*class Patttern
{
	public static void main(String[] args)
	{    
	int n=5;
	for (int i=0;i<n;i++)
	{
		for(int j=0;j<n;j++)
		{
		if (i==0 || j==0 || i==n-1 || j==n-1)
		 System.out.print("* ");
		else
		  System.out.print("  ");
		}
		System.out.println();
	}
	
	}

}
*/
// to print right angle triangle
class Patttern
{
	public static void main(String[] args)
	{    
	int n=11;
	for (int i=0;i<n;i++)
	{
		for(int j=0;j<n;j++)
		{
		if (i>n/2 && j<n/2 || i+j==n-1 ||  i<n/2 && j>n/2 || i==j  )
		 System.out.print(" * ");
		else
		  System.out.print("  ");
		}
		System.out.println();
	}
	
	}

}


