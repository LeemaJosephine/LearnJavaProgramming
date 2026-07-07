package day3;

public class SampleApplication {


	public int a;
	public int b;
	
	private int d; 

	static int c;
	
	// Non-static method with parameter without return type
	public void assignValue(int a, int num2) {
		
		this.a=a;  // this keyword is used to differentiate global and local variable when the names are same.
		b = num2;
	}
	
	// Non-static method without parameter with return type
	public int add() {
		
		c = a + b;
		return c;
	}
	
	public void sub() {
		
		c = a - b;
	}
	
	// Static method with return type
	public static String welcomMessage() {
		
		return "Welcome";
	}
	
	private void sample() {
		
		System.out.println("Iam private method");
	}
	
	// Static method with parameter without return type
	public static void display(String msg) {
		
		System.out.println(msg + c);
	}
	
}
