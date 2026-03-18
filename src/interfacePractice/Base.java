package interfacePractice;

import inheritancePractice.Machine;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Mechine m1 = new Mechine(7);
		m1.start();
		Person p1 = new Person();
		p1.greeting();
		p1.name = "vikeey";
		info i1 = new Person();
		i1.showInfo();
		info i2 = m1;
		i2.showInfo();

	}

}
