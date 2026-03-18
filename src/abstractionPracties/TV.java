package abstractionPracties;

public class TV extends Machine {

	@Override
	public void start() {
		System.out.println("TV started");
		
	}

	@Override
	public void login() {
		System.out.println("TV login");
		
	}

	@Override
	public void shutdown() {
		System.out.println("TV shudown");
		
	}

	@Override
	public void runall() {
		// TODO Auto-generated method stub
		super.runall();
	}

}
