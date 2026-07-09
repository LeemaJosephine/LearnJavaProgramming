package day6;

public class Calculator {

	int num1;
	int num2;
	int num3;
	int result;
	
	public void add(int a, int b) {
		
		num1 = a;
		num2 = b;
		result = num1 + num2;
		System.out.println("The addition of two numbers is: " +result);
	}
	
	public void add(int a, int b, int c) {  // Method Overloading
		
		num1 =a;
		num2 = b;
		num3 = c;
		result = num1 + num2 + num3;
		System.out.println("The addition of three numbers: "+result);
	}
	
	public void add(double num1 , double num2) {
		
		System.out.println(num1+num2);
	}
	
	public void sub(int a, int b) {
		
		num1 = a;
		num2 = b;
		result = num1 - num2;
		System.out.println("The subtraction of two numnbers is: "+result);
	}
	
	
}
