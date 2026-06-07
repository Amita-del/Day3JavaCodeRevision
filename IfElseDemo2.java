public class IfElseDemo2
{
	public static void main(String[] args) 
	{
		int num=13;
		//Find square root if number is positive and contains exactly two digits
		if(num>9 && num<100)
		{
			double res=Math.sqrt(num);
			System.out.println(res);
		}
		else
		{
			System.out.println("Invalid number!");
		}
		System.out.println("Program ended!");
	}
}
