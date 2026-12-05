package Week3Tutorial3;


class Competitor{
	
}

class Shooter extends Competitor{
	public void getOverallScore() {
		System.out.println("Overall score is 100");
	}
}

public class task3 {

	public static void main(String[] args) {
		Competitor c = new Shooter();
		c.getOverallScore();
	}

}
