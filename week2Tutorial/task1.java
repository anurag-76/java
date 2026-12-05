package week2Tutorial;

class Person{
	String name;
	int age;
	
	void displayInfo() {
		System.out.println(name);
		System.out.println(age);
	}
}

class student extends Person{
	int rollno;
	
	void study() {
		System.out.println("Learning Java OOP");
	}
}

class teacher extends Person{
	String subject;
}


public class task1 {

	public static void main(String[] args) {
		student s1 = new student();
		s1.name = "Anurag Patel";
		s1.age = 20;
		s1.displayInfo();
		s1.study();
		
		teacher t1 = new teacher();
		t1.name="Sumit Karki";
		t1.age = 39;
		t1.displayInfo();
	}

}
