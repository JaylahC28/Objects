package CakeShop;

public class Cake {
	private String flavor;
	private int tiers;
	private double price;

	public void setFlavor(String flavors){
	{flavor = flavors;}
	}

	public void setTiers(int tier){
	{tiers = tier;}
	}

	public void setPrice(double prices){
	{price = prices;}
	}

	public void printCard(){
		System.out.println(
		"A" + tiers + "tiers" + flavor + "cake\t\t$" + price + String.format("%.2f, price")
	);
	}
}
