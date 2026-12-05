package week2Tutorial;


class Animal1{
	String name;
	int weight;
	
	void makeSound() {
		System.out.println("Parent making sound");
	}
	
	Animal1(String name , int weight){
		this.name = name ;
		this.weight = weight;
	}
	
}

class cat1 extends Animal1{
	String breed;
	
	
	cat1(String name, int weight , String breed){
		super(name,weight);
		this.breed = breed;
	}
	
	@Override
	
	void makeSound(){
		super.makeSound();
		System.out.println("making sound");
	}
}


	
public class task7 {

	public static void main(String[] args) {
		cat1 c2 = new cat1("persian cat",12,"persian");
		c2.makeSound();
		

	}

}
