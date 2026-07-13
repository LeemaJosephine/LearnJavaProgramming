package day8;

public class ConcreteClass extends Calculator{

	@Override
	public void add() {
		// TODO Auto-generated method stub
		System.out.println("Add method");
	}

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		System.out.println("Sub method");
	}

	@Override
	public int mul() {
		// TODO Auto-generated method stub
		return 10;
	}

	@Override
	public void div() {
		// TODO Auto-generated method stub
		System.out.println("Division method");
	}

}
