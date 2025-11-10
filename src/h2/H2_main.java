package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = true;
		boolean c = true;
		
		int input = 11;
		
		switch (input) {
		case 0:
			x = false;
			y = false;
			break;
		case 1:
			x = false;
			y = true;
			break;
		case 10:
			x = true;
			y = false;
			break;
		case 11:
			x = true;
			y = true;
			break;
		default:
			System.out.println("Keiner der zugelassenen Werte für input");
		}
		boolean E1 = x;
		boolean E2 = y;
		boolean E3 = y != x;
		
		if (E1 == true && E2 == true) {
			a = true;
		}else {
			a = false;
		}
		
		if (E1 == true || E3 == true) {
			b = true;
		}else {
			b = false;
		}
		if (x == true && y == false || x == false && y == false) {
			c = true;
		}else {
			c = false;
		}
		
		System.out.println("x = " + x);
		System.out.println("y = " + y);
		System.out.println("a = " + a); 
		System.out.println("b = " + b); 
		System.out.println("c = " +c);

	}

}
