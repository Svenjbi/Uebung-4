package h3;

public class H3_main {
	public static void main(String[] args) {
		
		float celsiusFloat = 14.2f;
		float fahrenheitFloat;
		double celsiusDouble = 14.2;
		double fahrenheitDouble;
		
		fahrenheitFloat = celsiusFloat * (9f/5f) + 32;
		fahrenheitDouble = celsiusDouble * (9.0/5.0) + 32;
		
		System.out.println("Celsius mit Float = " + celsiusFloat);
		System.out.println("Fahrenheit mit Float = " + fahrenheitFloat);
		System.out.println("Celsius mit doubel = " + celsiusDouble);
		System.out.println("Fahrenheit mit Double = " + fahrenheitDouble);



	}

}
