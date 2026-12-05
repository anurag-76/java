package week2Tutorial;

class GrandParent{
	
	public void displayGrant() {
		System.out.println("I am Grandparent");
	}
}

class Parent2 extends GrandParent{
	void displayParent() {
		System.out.println("I am Parent");
	}
}

class Child extends Parent2{
	void displayChild() {
		System.out.println("I am Child");
	}
}

public class task4 {

	public static void main(String[] args) {
		Child c = new Child();
		c.displayChild();
		c.displayParent();
		c.displayGrant();

	}

}
