package inheritancePractice;
import javaLoops.ForLoop;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Machine car1 = new Machine();
		car car2 = new car();
		ForLoop person1 = new ForLoop();
		person1.age ="29";
		
		car1.start();
		car2.Drifting();
		car1.stop();
		
		car2.start();
		car2.Drifting();
		car2.stop();
		
	}

}







