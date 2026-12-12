package week3Workshop3;

public class Competitor {

    private int age;
    private String gender;
    
    
    Competitor(){
    }
    
    Competitor(int age, String gender) {

        this.age = age;
        this.gender = gender;
    }

    public double getOverallScore() {
        return 100;
    }

    public void getFullDetails() {

        System.out.println("Age: " + age);
        System.out.println("gender: " + gender);
        System.out.println("Score: " + getOverallScore());
    }
}