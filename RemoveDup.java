import java.util.Arrays;
class RemoveDup {
    
    public static int[] solve(int[] a) {
        int count = 0;

        // Step 1: Mark duplicates with Integer.MIN_VALUE
        for (int i = 0; i < a.length; i++) {
            if (a[i] == Integer.MIN_VALUE) continue;

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    a[j] = Integer.MIN_VALUE;  // mark duplicate
                }
            }
        }

        // Step 2: Create result array without duplicates
        int[] res = new int[a.length - count];
        int x = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != Integer.MIN_VALUE) {
                res[x++] = a[i];
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[] a = {7, 6, 3, 6, 4, 1, 2, 4};
        System.out.println("Original Array: " + Arrays.toString(a));

        int[] res = solve(a);
        System.out.println("After Removing Duplicates: " + Arrays.toString(res));
    }
}



/*
int[] a = {7, 6, 3, 6, 4, 1, 2, 4};
Step 1: Mark duplicates with Integer.MIN_VALUE
We initialize:

count = 0;
Now we go through each element using a nested loop to compare with the rest of the array.

Outer loop i = 0, a[0] = 7:
Compare with a[1] = 6 ? not equal

a[2] = 3 ? not equal

a[3] = 6 ? not equal

a[4] = 4 ? not equal

a[5] = 1 ? not equal

a[6] = 2 ? not equal

a[7] = 4 ? not equal
 No duplicates of 7 found.

i = 1, a[1] = 6:
j = 2 ? a[2] = 3 ? not equal

j = 3 ? a[3] = 6 ? ? duplicate found
? Set a[3] = Integer.MIN_VALUE
? count = 1

Updated array:
[7, 6, 3, MIN, 4, 1, 2, 4]
i = 2, a[2] = 3:
j = 3 ? MIN ? skip

j = 4 ? 4 ? not equal

j = 5 ? 1 ? not equal

j = 6 ? 2 ? not equal

j = 7 ? 4 ? not equal
No duplicate of 3

 i = 3, a[3] = MIN ? skip
 i = 4, a[4] = 4:
j = 5 ? 1 ? not equal

j = 6 ? 2 ? not equal

j = 7 ? 4 ? ? duplicate found
? Set a[7] = Integer.MIN_VALUE
? count = 2

Updated array:

csharp
Copy
Edit
[7, 6, 3, MIN, 4, 1, 2, MIN]
i = 5, a[5] = 1 ? no duplicates in the rest
i = 6, a[6] = 2 ? no duplicates in the rest
i = 7, a[7] = MIN ? skip
End of Step 1:
Modified array:

csharp
Copy
Edit
[7, 6, 3, MIN, 4, 1, 2, MIN]
Count of duplicates = 2
So result array size = 8 - 2 = 6

Step 2: Build the result array res[] of size 6
Start inserting only the non-Integer.MIN_VALUE elements:

a[0] = 7 ? res[0] = 7

a[1] = 6 ? res[1] = 6

a[2] = 3 ? res[2] = 3

a[3] = MIN ? skip

a[4] = 4 ? res[3] = 4

a[5] = 1 ? res[4] = 1

a[6] = 2 ? res[5] = 2

a[7] = MIN ? skip

Final Result:
java
Copy
Edit
res = [7, 6, 3, 4, 1, 2]
*/