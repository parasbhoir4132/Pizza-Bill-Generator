package PizzaBillGen;

public class Main {

	public static void main(String[] arg) {
//		Pizza basePizza = new Pizza(true);
//		
//		basePizza.addExtraCheese();
//		basePizza.addExtraToppings();
//		basePizza.takeAway();
//		basePizza.getBill();
//		
		DeluxePizza dp = new DeluxePizza(true);
//		dp.addExtraCheese();
//		dp.addExtraToppings();
		dp.takeAway();
		dp.getBill();
	}
	
}

