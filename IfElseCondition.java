public class IfElseCondition 
{
	public static void main(String[] args) 
	{
		int year=2028;
		//if year is multiple of 4 and not multiple of 100 or multiple of 400 then
		if(year%4==0 && year%100!=0 || year%400==0)
		{
			System.out.println("This year is a leap year !");
		}
		else
		{
			System.out.println("This year is not a leap year !");
		}
		System.out.println("Program ended!");
	}
}
