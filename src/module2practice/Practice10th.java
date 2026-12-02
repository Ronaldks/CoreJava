package module2practice;

abstract class Delivery {
	int extraKM;
	static int totalDeliveries = 0;
	String personId;
	String itemName;

	public Delivery(int extraKM, String personId, String itemName) {
		this.extraKM = extraKM;
		this.personId = personId;
		this.itemName = itemName;
		totalDeliveries += 1;
	}

	abstract public void doDelivery();

}

class Standard extends Delivery {
	static int charge = 5;

	Standard(int extraKM, String personId, String itemName) {
		super(extraKM, personId, itemName);
	}

	@Override
	public void doDelivery() {

		double total = charge + (0.50 * extraKM);
		// return total;
		System.out.println("package of " + itemName + " delivered by " + personId);
		System.out.println("Total charges: " + total + "$");
		System.out.println();

	}

}

class Express extends Delivery {
	static int charge = 10;

	Express(int extraKM, String personId, String itemName) {
		super(extraKM, personId, itemName);

	}

	@Override
	public void doDelivery() {
		double total = charge + (1 * extraKM);
		// return total;
		System.out.println("package of " + itemName + " delivered by " + personId);
		System.out.println("Total charges: " + total + "$");
		System.out.println();

	}

}

class Overnight extends Delivery {
	static int charge = 20;

	public Overnight(int extraKM, String personId, String itemName) {
		super(extraKM, personId, itemName);
	}

	@Override
	public void doDelivery() {
		double total = charge + (1.50 * extraKM);
		// return total;
		System.out.println("package of " + itemName + " delivered by " + personId);
		System.out.println("Total charges: " + total + "$");
		System.out.println();

	}

}

public class Practice10th {

	public static void main(String[] args) {
		int abucount = 0;
		int ronaldCount = 0;
		int jithuCount = 0;
		int campbelCount = 0;

		Standard s1 = new Standard(4, "abu102", "iphone");
		// s1.doDelivery();

		Overnight o1 = new Overnight(5, "jithu123", "Macbook");
		// o1.doDelivery();

		Standard s2 = new Standard(2, "Campbel09", "facewash");
		// s2.doDelivery();

		Express e1 = new Express(10, "Ronald322", "Watch");
		// e1.doDelivery();

		Delivery[] deliveries = { s1, s2, o1, e1 };

		for (Delivery d : deliveries) {

			d.doDelivery();

			if (d.personId == "abu102") {
				abucount+=1;
			}
			
			else if(d.personId=="jithu123") {
				jithuCount+=1;
			}
			else if(d.personId=="Campbel09") {
				campbelCount+=1;
			}
			else if(d.personId=="Ronald322") {
				ronaldCount+=1;
			}
		}

		System.out.println("Toal orders: " + Delivery.totalDeliveries);
		System.out.println("total orders of Ronald322: "+ronaldCount);
		System.out.println("total orders of abu102: "+abucount);
		System.out.println("total orders of campbe109: "+campbelCount);
		System.out.println("total orders of jithu123: "+jithuCount);




	}

}
