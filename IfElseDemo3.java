public class IfElseDemo3 
{
	public static void main(String[] args) 
	{
		int num=25;
		//Find square root if number is multiple of 5 and even
		if(num%10==0)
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
