public class FindDiscount 
{
	static void calculateDiscount(int amount) 
	{
		double discount = 0.0;
		double payableAmount = 0.0;
		if (amount >= 10000) 
		{
			discount = amount * .20;
		} 
		else 
		{
			if (amount >= 8000 && amount < 10000) 
			{
				discount = amount * .15;
			} 
			else 
			{
				if (amount >= 5000 && amount < 8000) 
				{
					discount = amount * .10;
				}
				else
				{
					if (amount >= 2000 && amount < 5000) 
					{
						discount = amount * .05;
					} 
					else 
					{
						System.out.println("Sorry! no discount");
						return;// It will terminate method here
					}
				}
			}
		}
		payableAmount = amount - discount;
		System.out.println("Total discount is:" + discount);
		System.out.println("Amount to be paid:" + payableAmount);
	}// End of calculateDiscount

	public static void main(String[] args) 
	{
		calculateDiscount(1000);
	}
}
