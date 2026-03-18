package polymorphisumpractice;

public class Pbase {
	
	private String name = "Vishal";
	
	private void sayname() {
//		this is encapsulation
		System.out.println(name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Plant plant1 = new Plant();
		Tree T1 = new Tree();
		Plant p1 = T1;
		 
		p1.grow();
		plant1.grow();
//		this is possible
		T1.flowering();
//		this is not possible
//		plant1.flowering();
		Pbase name1 = new Pbase();
//		name1.sayname();
		Demo d1 = new Demo();
				d1.Nname();
	}

}
class Demo{
	void Nname() {
	Pbase p2 = new Pbase();
//	this is due to encapsulation
//	p2.sayname();
	}
}
