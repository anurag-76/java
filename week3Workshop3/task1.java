package week3Workshop3;
import java.util.ArrayList;

class XXXCompetitor{
	private int competitorID;
	private String level;
	private String country;
	private Name name;
	
	public void setCompetitorID(int competitorID) {
		if(competitorID >= 0) {
			this.competitorID = competitorID;
		}else {
			System.out.println("Invalid Competitor ID");
		}
		
	}
	
	public int getCompetitorID() {
		return competitorID;
	}
	
	
	
	public void setLevel(String level) {
		if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
			this.level = level;
		}else {
			System.out.println("Enter a valid level...");
		}
		
	}
	
	public String getLevel() {
		return level;
	}

	
	public void setCountry(String country) {
		this.country = country;
	}
	
	public String getCountry() {
		return country;
	}
	

	public void setName(Name name) {
		this.name = name;
	}
	
	public Name getName() {
		return name;
	}
	
	public void getOverallScore() {
	    System.out.println("Displaying overall score");
	}
	
	public double getOverallScore(int a, int b, int c) {
	    return (a + b + c) / 3.0;
	}

	public double getOverallScore(int a, int b, int c, String level) {
	    if (level.equals("Beginner")) {
	        return (a + b + c) / 3.0;
	    }
	    else if (level.equals("Intermediate")) {
	        return (a + b * 2 + c * 2) / 5.0;
	    }
	    else if (level.equals("Advanced")) {
	        return (a + b * 2 + c * 3) / 6.0;
	    }

	    else return 0;
	}
}

public class task1 {
	public static void main(String args[]) {
		Name name = new Name("Aayush","Patel");
		//PREVIOUS UPCASTING
//		XXXCompetitor c = new AdvancedCompetitor();
		
		
		//DOWNCASTING
//		Competitor c = new AdvancedCompetitor();
//
//		((AdvancedCompetitor) c).extraTraining();
		
//        Competitor com = new ArcheryCompetitor(25, "Female", 85);
//        com.getFullDetails();
//        System.out.println("\n"+"The Overall Score is :  "+com.getOverallScore()+"\n");
//
//        // This gives a compilation error:
////        com.experience();
//        
//        Competitor c1 = new ArcheryCompetitor();
//        Competitor c2 = new EsportsCompetitor();
//        Competitor c3 = new ShootingCompetitor();
//
//        ArrayList<Competitor> competitors = new ArrayList<>();
//
//        competitors.add();
//        competitors.add(c2);
//        competitors.add(c3);
//
//        for (Competitor all : competitors) {
//            all.getFullDetails();
//            System.out.println();
//        }
		
//        c.setCompetitorID(101);
//        c.setName(name);
//        c.setLevel("Intermediate");
//        c.setCountry("Nepal");
//        
//        System.out.println("ID: " + c.getCompetitorID());
//        System.out.println("Name: " + c.getName().toString());
//        System.out.println("Level: " + c.getLevel());
//        System.out.println("Country: " + c.getCountry()+"\n");
//        System.out.println("Method Overriding:");
//        c.getOverallScore();
//        System.out.println("\n"+"Method Overloading:");
//        System.out.println("Average of Scores: "+c.getOverallScore(30,40,50));
//        System.out.println("Weight Based on Level is : "+c.getOverallScore(20,60,120,"Intermediate"));
       

		
		//task12
//			ArrayList<Competitor> competitors = new ArrayList<>();
//	
//			competitors.add(new AdvancedCompetitor());
//			competitors.add(new EsportsCompetitor());
//			competitors.add(new ArcheryCompetitor());
//			competitors.add(new ShootingCompetitor());
//	
//			for (Competitor c : competitors) {
//	
//			    if (c instanceof AdvancedCompetitor) {
//			        ((AdvancedCompetitor) c).extraTraining();
//			    }
//	
//			    if (c instanceof EsportsCompetitor) {
//			        ((EsportsCompetitor) c).getGamePlayed();
//			    }
//			}
			//task12
		
		
//		//task13
//		Competitor c = new EsportsCompetitor();
//		if(c instanceof EsportsCompetitor) {
//			((EsportsCompetitor) c).getGamePlayed();
//		}
		
		//task14
		// Task 14

		// Task 14

		Competitor c = new ArcheryCompetitor();

		try {
		    EsportsCompetitor e = (EsportsCompetitor) c;
		}
		catch (ClassCastException ex) {
		    System.out.println("ClassCastException occurred!");
		}
	}
}
