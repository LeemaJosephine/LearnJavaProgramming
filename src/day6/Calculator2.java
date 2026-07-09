package day6;

public class Calculator2 extends Calculator{  // Single Inheritance

	int result;
	
	@Override 
	public void add(int num1, int num2) {  // Method Overriding 
		
		result = num1 + num2 + 1;
		System.out.println("The addtion with extra 1: "+result);
		
	}
	
	public void div(int num1, int num2) {
		
		result = num1 / num2;
		System.out.println("The division of teo numbers is: " +result);
	}
	
	public void mod(int num1, int num2) {
		
		result = num1 % num2;
		System.out.println("The mod of two numbers is: "+result);
	}
}
