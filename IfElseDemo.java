import java.util.Scanner;
public class IfElseDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int num=sc.nextInt();
		if(num>0)
		{
			double res=Math.sqrt(num);
			System.out.println(res);
		}
		else
		{
			System.out.println("Please enter a positive number!");
		}
		System.out.println("Program ended!");
	}
}