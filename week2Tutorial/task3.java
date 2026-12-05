package week2Tutorial;


class Person1{
	String name;
	int age;

}

class Employee extends Person1{
	int employeeId;
}

public class task3 {
	public static void main (String[] args) {
		Employee e1 = new Employee();
		e1.name = "Ravi Sastri";
		e1.age = 53;
		e1.employeeId= 2456;
		System.out.println("Name of person is : "+e1.name);
		System.out.println("Name of person is : "+e1.age);
		System.out.println("Name of person is : "+e1.employeeId);
		

	}

}
