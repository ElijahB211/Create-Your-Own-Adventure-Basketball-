import java.util.Scanner;
public class CYA {
	//choose your adventure
	public static int Level1(Scanner userChoice){
	    int choice = 0;
	    System.out.println("Tonight, you’re suited up in Raptors colors, heart pounding as Coach catches your eye. He gestures, wanting you to go in. This is your chance to prove yourself.");
	    	System.out.println();
		System.out.println("Do you ...");
		System.out.println("1: Go in the game?");
		System.out.println("2: Does not take the challenge?");
	    choice = userChoice.nextInt();	
		return choice;
	    
	}
	
	public static int Level2(Scanner userChoice2){
	    int choice2 = 0;
	    System.out.println("You’re on the court now, the game is on the line with the ball in your hands, and the arena buzzing with excitement. With LeBron guarding you, every decision counts. You can ‘shoot’ a jumper over him or ‘pass’ to the ball. What’s it going to be?");
	    	System.out.println();
		System.out.println("Do you ...");
		System.out.println("1: Take the shot of a lifetime?");
		System.out.println("2: Passes the ball to the best shooter on your team?");
	    choice2 = userChoice2.nextInt();	
		return choice2;
		
	}
	
    public static int Level3(Scanner userChoice3){
        int choice3 = 0;
        System.out.println("It is now time for the first press conference of your NBA career");
        System.out.println("You are asked to explain the reason of the game's outcome, how do you respond");
        System.out.println();
        System.out.println("Do you ...");
        System.out.println("1: answer cockily, saying you take all the credit for your team's win, also claiming the coaches did not help at all and your teammates were the reason the game was so close");
        System.out.println("2:  answer like a leader ,crediting the teamwork amongst the players, as the team chemistry now rises among the teammates. ");
        System.out.println("3: choose to promote your sponsorships over anything but slides in that the team could have done better and there is still things to improve on even if the point differential was only 1 point");
        choice3 = userChoice3.nextInt();
        return choice3;
    }

   public static int Level4(Scanner userChoice4){
        int choice4 = 0;
        System.out.println("You are now entering the NBA Finals");
        System.out.println("You are given the day to relax as you prepare for intense practices.");
        System.out.println();
        System.out.println("Do you ...");
        System.out.println("1: choose to Rock climbing alone! This is a bad decision to make, as since you are alone, there is no one to help you as you slip and fall to your doom.");
        System.out.println("2: go out late to a club in a urban area with no teammates.");
        System.out.println("3: go out to dinner with your teammates.");
        System.out.println("4: go put up shots in the gym.");
        choice4 = userChoice4.nextInt();
        return choice4;
    }
}