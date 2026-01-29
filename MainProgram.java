package program;

import mathematics.Addition;
import mathematics.Division;
import mathematics.geometry.Square;
import mathematics.geometry.Triangle;
import bank.CreditCard;
import bank.DebitCard;
import ecommerce.Product;
import ecommerce.Order;

class MainProgram {
	public static void main(String[] args){
		Addition addition = new Addition();
		addition.additionOperation1();
		addition.additionOperation2();
		
		System.out.println();
		
		Division division = new Division();
		division.divisionOperation1();
		division.divisionOperation2();
		
		System.out.println();
		
		Square square = new Square();
		square.squareOperation1();
		square.squareOperation2();
		
		System.out.println();
		
		Triangle triangle = new Triangle();
		triangle.triangleOperation1();
		triangle.triangleOperation2();
		
		System.out.println();		
		
		CreditCard creditCard = new CreditCard();
		creditCard.creditCardOperation1();
		creditCard.creditCardOperation2();
		
		System.out.println();
		
		DebitCard debitCard = new DebitCard();
		debitCard.debitCardOperation1();
		debitCard.debitCardOperation2();
		
		System.out.println();
		
		Product product = new Product();
		product.productOperation1();
		product.productOperation2();
		
		System.out.println();
		
		Order order = new Order();
		order.orderOperation1();
		order.orderOperation2();
		
		System.out.println();
	}
}