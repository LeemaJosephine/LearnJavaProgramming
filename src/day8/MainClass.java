package day8;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Implementation of Abstract class
		ConcreteClass obj = new ConcreteClass();
		obj.add();
		obj.div();
		obj.mul();
		obj.sub();
		obj.print();
		
		System.out.println();
		
		// Implementation of Interface
		InterfaceClass obj1 = new InterfaceClass();
		obj1.tan();
		obj1.display();
		obj1.mod();
		
		System.out.println();
		
		// Implementation of Multiple Inheritance
		AdvancedCalc obj2 = new AdvancedCalc();
		obj2.add();
		obj2.div();
		obj2.display();
		obj2.mod();
		obj2.print();
	}

}
