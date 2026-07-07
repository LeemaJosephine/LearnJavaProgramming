package day2;

public class VariableTypes {

	int num=10;
	int num2=20;  // Global Variable
	int num3;
	
	public void add(int a, int b) {  // receive the parameter
		
		num3 = a + b;  
	}
	
	public void sub() {
		
		int sub = num - num2; // local variable
		System.out.println("The value for subtraction: " +sub);
	}
	
	public void display(String message) { 
		
		System.out.println(message);
		System.out.println("The value for addition: " +num3);
	}
	
	public static void total() {
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		VariableTypes obj = new VariableTypes();
		obj.add(10,20);  // passing the parameter
		obj.display("Welcome");
		obj.sub();  // method without parameter
		total();  // When calling the static method in same class
		VariableTypes.total();  // When calling the static method in different class
		

	}

}
