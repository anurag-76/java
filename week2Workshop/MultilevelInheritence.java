package week2Workshop;

class Person{
	public void displayInfo() {
		System.out.println("Displaying Infos");
	}
}

class Employee extends Person{
	public void displayRole() {
		System.out.println("Displaying Roles");
	}
}


class Manager extends Employee{
	public void displayDepartment() {
		System.out.println("Displaying Department");
	}
}

public class MultilevelInheritence {

	public static void main(String[] args) {
		
		Manager m = new Manager();
		m.displayDepartment();
		m.displayRole();
		m.displayInfo();
	}

}
