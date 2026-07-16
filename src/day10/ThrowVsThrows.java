package day10;

public class ThrowVsThrows {

	int age = 10;
	
	public void calculateAge() throws Exception {
		
		if(age >= 18) {
			
			System.out.println("Youre eligible to vote");
		} else {
			
			System.out.println("Not eligible");
			throw new ArithmeticException();
		}
		
	}
	
	public static void main(String[] args) throws Exception {
		
		ThrowVsThrows obj = new ThrowVsThrows();
		obj.calculateAge();
	}
}
