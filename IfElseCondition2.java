public class IfElseCondition2
{
	public static void main(String[] args) 
	{
		int num=-81;
		//find square root of the given number if number is positive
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
