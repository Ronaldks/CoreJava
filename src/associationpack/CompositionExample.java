package associationpack;

class Engine{
	String type;
	Engine(String type){
		this.type=type;
	}
}

class Bentley{
	Engine engine;
	
	Bentley(String engineType){
		this.engine=new Engine(engineType);
	}
}

public class CompositionExample {

	public static void main(String[] args) {
		
		Bentley car=new Bentley("V8");
		System.out.println("Bentley has engine: "+car.engine.type);

	}

}
