package day3;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SampleApplication obj = new SampleApplication();
		
		// Using Scanner class read input from console
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value for a: ");
		int a = sc.nextInt();
		System.out.println("Enter the value for b: ");
		int b = sc.nextInt();
		
//		System.out.println("Enter values to practice Scanner: 1. String 2. Float 3.Double 4.Boolean 5. Short");
//		String msg = sc.next();
//		System.out.println(msg);
//		float num = sc.nextFloat();
//		System.out.println(num);
//		double num1 = sc.nextDouble();
//		System.out.println(num1);
//		boolean flag = sc.nextBoolean();
//		System.out.println(flag);
//		short num3 = sc.nextShort();
//		System.out.println(num3);		
			
//		int a = 10;  // data hardcode 
//		int b = 20;
		
		obj.assignValue(a, b);
		int sum = obj.add();
		System.out.println(SampleApplication.welcomMessage());
		System.out.println("The return value from add method: " + sum);
		SampleApplication.display("The calculated value is: ");
		obj.sub();
		SampleApplication.display("The calculated value is: ");
	}

}
