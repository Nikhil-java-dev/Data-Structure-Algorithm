package electricityBillProject;

import java.util.Scanner;

public class ElectricityBill {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("=======ElectricityBill generator========");
			System.out.println("PRESS 1 -> For Total unit Consumed!");
			System.out.println("PRESS 2 -> EXIT");
			System.out.println("Enter your choice...");
			choice = sc.nextInt();
			
			switch(choice) {
				case 1:
					System.out.println("Enter the bill consumed");
					double unit = sc.nextDouble  ();
					double charge = electricityBill(unit);
					charge = charge + charge * 0.18;
					System.out.println("Electricity Bill with 18% GST is: " + charge);
					break;
				case 2:
					System.out.println("Exit");
					break;
				default:
					System.out.println("invalid!");
					sc.close();
			}
		}while(choice != 2);
	}
	
	public static double electricityBill(double unit) {
		double charge = 0;
		if(unit <= 50)
			charge = unit * 8;
		else if(unit <= 75 )
			charge = (50 * 8) + (unit - 50) * 10;
		else if(unit <= 100)
			charge = (50 * 8) + (25 * 10) + (unit - 75) *12;
		else
			charge = (50 * 8) + (25 * 10) + (25 * 12) + (unit - 100) * 18;
		return charge;
	}
}
