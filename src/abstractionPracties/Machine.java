package abstractionPracties;

public abstract class Machine {
	
	private int id;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	public void name() {
		System.out.println("This is machine name");

	}
	public abstract void start();
	public abstract void login();
	public abstract void shutdown();
	
	public void runall() {
		start();
		login();
		shutdown();
	}
	

}
