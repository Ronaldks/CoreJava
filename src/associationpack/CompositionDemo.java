package associationpack;

class Room{
	String roomName;
	
	public Room(String roomName) {
		this.roomName=roomName;
	}
	
	void showRoom() {
		System.out.println("My house has: "+roomName);
	}
}


class House{
	Room kitchen;
	Room dining;
	Room masterbed;
	
	public House() {
		kitchen=new Room("main kitchen");
		dining=new Room("Dining area");
		masterbed=new Room("Master bedrrom");
	}
	
	void showHouse() {
		System.out.println("My house!!!");
		kitchen.showRoom();
		dining.showRoom();
		masterbed.showRoom();
	}
}

public class CompositionDemo {

	public static void main(String[] args) {
		
		House h1=new House();
		h1.showHouse();

	}

}
