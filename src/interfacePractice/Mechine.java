package interfacePractice;

public class Mechine implements info {
	public Mechine(int id) {
		this.id = id;
	}

	int id = 9;

	void start() {
		System.out.println("Machine Started");
	}

	public void showInfo() {
		// TODO Auto-generated method stub
		System.out.println("the is is : " + id);
	}

}
