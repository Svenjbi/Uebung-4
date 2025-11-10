package h1;

public class H1_main {

	public static void main(String[] args) {
		int zone = 5;
		double price;
		
		switch(zone) {
		case 1:
			price = 2.00;
			System.out.println("Price = " + price);
			break;
		case 2:
			price =2.35;
			System.out.println("Price = " + price);
			break;
		case 3, 4:
			price = 2.85;
			System.out.println("Price = " + price);
			break;
		case 5:
			price = 3.55;
			System.out.println("Price = " + price);
			break;
		default:
			price = 4.00;
			System.out.println("Price = " + price);
			break;
			
		
		}
	}

}
