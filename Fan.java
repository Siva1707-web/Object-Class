import java.io.*;
import java.util.*;

class fan1 {

	private int price;
	private String type;
	private int RPM;

	public void getdetails() {
		Scanner s = new Scanner(System.in);
		
		System.out.print("Enter the price : ");
		price = s.nextInt();

		System.out.print("Enter the type : ");
		s.nextLine();
		type = s.nextLine();

		System.out.print("Enter the RPM : ");
		RPM = s.nextInt();
	}

	public void displaydetails() {
		System.out.println("Price : " + price);
		System.out.println("Price : " + type);
		System.out.println("RPM : " + RPM);
	}
}

class Fan {
	public static void main(String[] args) {

		fan1 f1 = new fan1();
		fan1 f2 = new fan1();
		
		System.out.println("Fan 1");
		f1.getdetails();

		System.out.println("Fan 2");
		f2.getdetails();
	
		System.out.println("Fan 1 Details");
		f1.displaydetails();
		
		System.out.println("Fan 2 Details");
		f2.displaydetails();
	}
}