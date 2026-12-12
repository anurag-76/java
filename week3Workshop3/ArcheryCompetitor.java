package week3Workshop3;

public class ArcheryCompetitor extends Competitor {

    private int score;
    
    ArcheryCompetitor(){
    	
    }

    public ArcheryCompetitor(int age, String gender, int score) {

        super(age, gender);

        this.score = score;
    }

    @Override
    public double getOverallScore() {
        return score;
    }

    public void experience() {
        System.out.println("I am an Archer since 2018.");
    }
    
    @Override
    public void getFullDetails() {
        System.out.println("Archery Competitor Details");
    }
}