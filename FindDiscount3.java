public class FindDiscount3
{
	static void calculateDiscount(int amount) 
	{
		double discount=0.0;
		double payableAmount=0.0;
		if(amount>=10000)
		{
			System.out.println("20% discount");
			discount=amount*.20;
		}
		else
		{
			if(amount>=8000)
			{
				System.out.println("15% discount");
				discount=amount*.15;	
			}
			else
			{
				if(amount>=5000)
				{
					System.out.println("10% discount");
					discount=amount*.10;	
				}
				else
				{
					if(amount>=2000)
					{
						System.out.println("5% discount");
						discount=amount*.05;	
					}	
					else
					{
						System.out.println("No discount!");
						return;
					}
				}
			}
		}
		payableAmount=amount-discount;
		System.out.println("Total discount:"+discount);
		System.out.println("Amount to be paid:"+payableAmount);
	}
	public static void main(String[] args) 
	{
		calculateDiscount(13000);
		calculateDiscount(1000);
		calculateDiscount(4000);
		calculateDiscount(7000);
		calculateDiscount(9000);
	}
}
