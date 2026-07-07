package day4;

public class AccessModifierSample {

	public int num1 = 10;  // any class, any package within same project can access
	public int num2;
	
	private int num3 = 15;  // only within the class it is accessible
	private int num4;
	
	protected int num6 = 10;
	
	int num5 = 12; // default -> within the package the classes can access
	public void display() {
		
		System.out.println("Welcome");
	}
	
	private void message() {
		
		System.out.println("Private method");
	}
	
	void show() {   // default 
		
	}
	
	protected void print() {
		
		System.out.println("Hello");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		AccessModifierSample obj = new AccessModifierSample();
		System.out.println(obj.num1);
		obj.num2 = 20;
		obj.display();
		System.out.println(obj.num3);
		System.out.println(obj.num4);
		obj.message();
		obj.print();
	}

}
