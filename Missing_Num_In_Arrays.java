import java.util.Arrays;
class Missing_Num_In_Arrays
{
	public static void Missing_Num_In_Arrays(int[]a)
	{
	int k=1;
	for(int i=0 ;i<a.length;i++,k++)
		{
		if(a[i]!=k)
			{
			System.out.println(k + " " );
			i--;
			}
		}
	}
	public static void main(String[] args)
	{
		int[]a={1,3,6,7};
		System.out.println(Arrays.toString(a));
		Missing_Num_In_Arrays(a);
	}
			
}

/* 
| Iteration | `i` | `k` | `a[i]` | Condition `a[i] != k` | Action                          |
| --------- | --- | --- | ------ | --------------------- | ------------------------------- |
| 1         | 0   | 1   | 1      | false                 | nothing, move on                |
| 2         | 1   | 2   | 3      | true                  | print 2, do `i--` ? i becomes 0 |
| 3         | 1   | 3   | 3      | false                 | move on                         |
| 4         | 2   | 4   | 6      | true                  | print 4, do `i--` ? i becomes 1 |
| 5         | 2   | 5   | 6      | true                  | print 5, do `i--` ? i becomes 1 |
| 6         | 2   | 6   | 6      | false                 | move on                         |
| 7         | 3   | 7   | 7      | false                 | move on                         |
*/