package PizzaBillGen;

public class Pizza {

	private int price;
	private boolean veg;
	private int extraCheesePrice=100;
	private int extraToppingPrice=150;
	private int backPack=20;
	
	private int basePizzaPrice ;

	private boolean isaddExtraCheese= false;
	private boolean isaddExtraTopping = false;
	private boolean isOptedTakeAway= false;
	
	
	
	
	public Pizza(boolean veg) {
		this.veg=veg;
		if(this.veg) {
			this.price = 300;	
		}else {
			this.price =400;
		}
		basePizzaPrice = this.price;
		
	}
	
	public void addExtraCheese() {
        isaddExtraCheese=true;
		this.price += extraCheesePrice;
	}
	
	public void addExtraToppings() {
        isaddExtraTopping=true;
		this.price += extraToppingPrice;
	}
	
	public void takeAway() {
        isOptedTakeAway =true;
		this.price +=backPack;
	}
	
	public void getBill() {
		String Bill = "";
		
		System.out.println("Base pizza : " + basePizzaPrice);
		
		if(isaddExtraCheese) {
			Bill += "Extra Cheese Added :" + extraCheesePrice + "\n";
		}
		if(isaddExtraTopping) {
			Bill += "Extra Topping added :"   + extraToppingPrice + "\n"; 
		}
		if(isOptedTakeAway) {
			Bill += "Take Away :" + backPack + "\n" ;
		}
		
		Bill += "Bill : " + this.price + "\n";
		System.out.println(Bill);
		
	}
	
}
