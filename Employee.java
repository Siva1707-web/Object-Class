import java.io.*;
import java.util.*;

class employee1 {
	
	private String type;
	private int salary;
	private int hike;

	public void getdetails() {
		Scanner s = new Scanner(System.in);
	
		System.out.print("Enter the Type : ");
		type = s.nextLine();

		System.out.print("Enter the salary : ");
		salary = s.nextInt();

		System.out.print("Enter the hike : ");
		hike = s.nextInt();
	}

	public void displaydetails() {
		System.out.println("Type : " + type);
		System.out.println("Salary : " + salary);
		System.out.println("Hike : " + hike + "%");
	}
}

class Employee {
	public static void main(String[] args) {

		employee1 e1 = new employee1();
		employee1 e2 = new employee1();

		System.out.println("Employee 1");
		e1.getdetails();

		System.out.println("Employee 2");
		e2.getdetails();

		System.out.println("Employee 1 details");
		e1.displaydetails();

		System.out.println("Employee 2 details");
		e2.displaydetails();
	}
}