
import java.util.Scanner;
class CheckCharacter
{
static Scanner sc=new Scanner(System.in);

public static void main(String[] args)

{
	System.out. print("\t\t\tEnter the Character:");
	char data=sc.next().charAt(0);
	if (data>='A' && data <= 'Z' || data>='a' && data <= 'z')
{

//Letter

	if(data == 'A'||data == 'E' ||data == 'I' ||data == 'O'||data =='U'||
	   data == 'a'|| data == 'e'|| data == 'i'||data == 'o'||data == 'u')
			System.out.println("\t\t\tBro You are Vowel");
	else

		System.out.println("\t\t\tBro You are Consonent");
}

	else if(data>='0' && data <= '9')
	System.out.println("abc");
}
}


