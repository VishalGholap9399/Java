package polymorphisumpractice;

public class Tree extends Plant {

	@Override
	void grow() {
		System.out.println("Tree Growing");
	}
	void flowering() {
		System.out.println("Tree flowering");
	}
}
