package module2practice;

import java.util.Scanner;

abstract class Hotel {

	int nights;
	String checkinDate;
	String checkoutDate;
	//int month;

	public Hotel(int nights, String checkinDate, String checkoutDate) {
		this.nights = nights;
		this.checkinDate = checkinDate;
		this.checkoutDate = checkoutDate;
		//this.month=month;

	}

	abstract double totalRate();

}

class StandardRoom extends Hotel {

	public StandardRoom(int nights, String checkinDate, String checkoutDate) {
		super(nights, checkinDate, checkoutDate);
	}

	@Override
	double totalRate() {

		int rate = 100;

		double total = rate * nights;
		System.out.println("Rate:$100/night");

		return total;
	}
	
//	void applyDosicount() {
//		if(month==1||month==2||month==3||month==4||month==5) {
//			double discountedAmount=total
//		}
//	}
	
	

}

class Deluxe extends Hotel {

	public Deluxe(int nights, String checkinDate, String checkoutDate) {
		super(nights, checkinDate, checkoutDate);
	}

	@Override
	double totalRate() {

		int rate = 150;

		double total = rate * nights;
		System.out.println("Rate:$150/night");

		return total;
	}

}

class Suite extends Hotel {

	public Suite(int nights, String checkinDate, String checkoutDate) {
		super(nights, checkinDate, checkoutDate);
	}

	@Override
	double totalRate() {

		int rate = 250;

		double total = rate * nights;
		System.out.println("Rate:$250/night");

		return total;
	}

}

public class Practice7th {
	
	
	public static double applyDisocunt(double total,int month) {
		
		if(month>=1 && month<=5) {
			return total* 0.10;
		}
		
		else if(month>=6 && month<=8) {
			return 0;
		}
		else {
			return total*0.20;
		}
		
		
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("====Hotel Booking System====");

		System.out.println("Enter Room Type (Standard/Deluxe/Suite): ");
		String roomType = sc.next();

		System.out.println("Enter Check-In Date: ");
		String checkinDate = sc.next();

		System.out.println("Enter Check-Out Date: ");
		String checkoutDate = sc.next();

		System.out.println("Enter the number of nights: ");
		int nights = sc.nextInt();
		
		System.out.println("Enter the month: ");
		int month=sc.nextInt();

		Hotel hotel;

		switch (roomType.toLowerCase()) {

		case "standard":
			hotel = new StandardRoom(nights, checkinDate, checkoutDate);

			break;

		case "deluxe":
			hotel = new Deluxe(nights, checkinDate, checkoutDate);
			break;

		case "suite":
			hotel = new Suite(nights, checkinDate, checkoutDate);
			break;
		default:
			System.out.println("Invalid Room Type");
			return;
		}
		
//		double applyDiscount(int month) {
//			if(month==1|| month==2|| month==3 || month==4|| month==5) {
//				return 0.10;
//			}
//			else if(month==6||month==7||month==8) {
//				return 
//			}
//		}


		System.out.println("============Booking Details=======");
		System.out.println();
		System.out.println("Room: "+roomType);
		System.out.println();
		System.out.println("Check-In: "+checkinDate);
		System.out.println();
		System.out.println("Check-Out: "+checkoutDate);
		System.out.println();
		System.out.println("Nights: "+nights);
		System.out.println();
		
		double total = hotel.totalRate();
		double discount=applyDisocunt(total, month);
		double afterdiscount=total-discount;
		double tax = 8.0 / 100;
		double taxAmount = afterdiscount * tax;
		double finalAmount = total + taxAmount;
		System.out.println("Subtotal: $" + total);
		System.out.println();
		System.out.println("After discount: "+discount);
		System.out.println();
		System.out.println("Tax(8%): "+taxAmount);
		System.out.println();
		System.out.println("Total amount: " + finalAmount);

	}

}
