package week2Workshop;


class Animall{
	Animall(){
		System.out.println("Animal Created");
	}
	
}

class dogg extends Animall{
	
	dogg(){
		super();
		System.out.println("Dog created");
	}
}

public class AccessParentClassConstructor {
	public static void main(String[] args) {
		dogg d = new dogg();
	}
}
