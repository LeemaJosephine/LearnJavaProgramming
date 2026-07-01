package day2;

public class CalculatorApp {

	int num1=10;
	
	// Primitive Data-types
	
	// Whole number
	int num2=20;
	byte a = -127;
	short d = 1234;
	long e = 1231312;
	
	// Decimal values
	float b = 12.565F;
	double c = 12.3231131;
	
	// true or false
	boolean flag= true;
	
	// To store single character
	char character = 'a';
	
	// Non-primitive data-type
	String name ="Arun";  // to store sequence of characters. 
	
	public void add() {
		
		int num3 = num1 + num2;
		System.out.println("The addition of num1 and num2 is: " + num3);  // + concatenation
	}
	
	public void sub() {
		
		int num3 = num1 - num2;
		System.out.println("The subtraction of num1 and num2 is: " + num3); 
	}
	
	public static void main(String[] args) {  // Java execution starts 
		// TODO Auto-generated method stub

		CalculatorApp obj = new CalculatorApp();  // creating object
		obj.add();  // calling the method
		obj.sub();
	}

}
