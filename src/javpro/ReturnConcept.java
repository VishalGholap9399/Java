package javpro;

class demoage {
	int age;

	int calculatedAge() {
		int myAge = 50 - 25;
		return myAge;
	}

	int getAge() {
		return age;
	}
	void sayMyName(String myName) {
		System.out.println(myName);
	}
}

public class ReturnConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		demoage demoObj = new demoage();
		demoObj.age = 80;
		int myCurrentAge = demoObj.calculatedAge();
		System.out.println(myCurrentAge);
		int newAge = demoObj.getAge();
		System.out.println(newAge);
//		String name = "Vishal";
		demoObj.sayMyName("vishal");

	}

}
