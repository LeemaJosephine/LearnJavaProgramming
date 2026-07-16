package day10;

public class FinalKeyword {

	final int x = 10;
	static final int z = 15;
	
	
	public void display() {
		
		// x = 20; // Error
		
		final int y = 10;
		// z = 20; // error
		// y = 20; // error
		
		
		System.out.println(x +" "+y+" "+z);
	}
	
	public final void print() {
		
		System.out.println("Iam final method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FinalKeyword obj = new FinalKeyword();
		obj.display();
	}

}
