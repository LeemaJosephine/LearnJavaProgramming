package day6;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculator obj = new Calculator();
		obj.add(10, 20);
		obj.add(20, 10, 5);
		obj.sub(10, 5);
		
		// Creating object for Calculator4 - Hierarchical Inheritance
		Calculator4 obj1 = new Calculator4();
		obj1.add(10, 5);
		obj1.print();
		
		Calculator2 obj2 = new Calculator2();
		obj2.add(20, 5);
		obj2.div(10, 2);
	}

}
