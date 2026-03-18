package polymorphisumpractice;

class Machinee {
	void start() {
		System.out.println("Machine Start");
	}
}

class Camera extends Machinee {

	void start() {
		System.out.println("camera start");
	}

	void snap() {
		System.out.println("taking snap");
	}

}

class Machine {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Machinee machine1 = new Machinee();
		Camera camera1 = new Camera();
		
		Machinee machine2 = camera1;
		machine1.start();
		camera1.start();
		camera1.snap();
		
//		upcasting 
		machine2.start();
	
		
//		Downcasting
		Machinee machine3 = new Camera();
		Camera camera2 = (Camera) machine3;
		camera2.start();
		camera2.snap();

	}
}
