public class FindDiscount2
{
	static void calculateDiscount(int amount) 
	{
		if(amount<2000)
		{
			System.out.println("Sorry! no discount");
			return;// It will terminate method here
		}
		double discount = 0.0;
		double payableAmount = 0.0;
		if (amount >= 10000) 
			discount = amount * .20;
		else if (amount >= 8000) 
			discount = amount * .15;
	    else if (amount >= 5000) 
			discount = amount * .10;
		else if (amount >= 2000) 
			discount = amount * .05;
		payableAmount = amount - discount;
		System.out.println("Total discount is:" + discount);
		System.out.println("Amount to be paid:" + payableAmount);
	}// End of calculateDiscount

	public static void main(String[] args) 
	{
		calculateDiscount(1000);
		calculateDiscount(1900);
		calculateDiscount(1800);
	}
}
