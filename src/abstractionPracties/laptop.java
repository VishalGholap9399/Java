package abstractionPracties;

public class laptop extends Machine {

	@Override
	public void start() {
	System.out.println("laptop started");
		
	}

	@Override
	public void login() {
		System.out.println("laptop login succefully");
		
	}

	@Override
	public void shutdown() {
		System.out.println("laptop Shutdown");
		
	}
	

}
