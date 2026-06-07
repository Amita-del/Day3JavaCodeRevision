public class App 
{
	public static void main(String[] args) 
	{
		int num1=90,num2=30;
		int choice=6;
		//1.Addition 2.Subtraction 3.Multiplication 4. Division Other.Wrong
		if(choice==1)
		{
			System.out.println("Addition done!");
			System.out.println(num1+num2);
		}
		else
		{
			if(choice==2)
			{
				System.out.println("Subtraction done!");
				System.out.println(num1-num2);
			}
			else
			{
				if(choice==3)
				{
					System.out.println("Multiplication done!");
					System.out.println(num1*num2);
				}
				else
				{
					if(choice==4)
					{
						System.out.println("Division done!");
						System.out.println((float)num1/num2);
					}
					else
					{
						System.out.println("Wrong choice!");
					}
				}
			}
		}
		System.out.println("Program ended!");
	}
}
