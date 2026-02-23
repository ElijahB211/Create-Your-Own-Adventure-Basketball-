import java.util.Scanner;
public class Main
{

	public static void main( String[] arg) {
		int choice = 0;
		int choice2 = 0;
		int choice3 = 0;
		int choice4 = 0;
		Scanner userChoice = new Scanner(System.in);

		choice = CYA.Level1( userChoice);
		if( choice == 1) {
			System.out.println("You go into the game, nervous as the player guarding you is Lebron James");
			System.out.println(" ");
		}
		if( choice == 2) {
			System.out.println("You are looked down upon by the coach as your teammate takes this opportunity to shine and win the game for your team. You are then shipped away to the Shanghai Sharks with no chance of coming back to the NBA.");
			System.out.println("GAME OVER");
			System.out.println(" ");
			System.exit(0);
		}


		choice2 = CYA.Level2( userChoice);
		if( choice2 == 1) {
			System.out.println("You take the shot, the ball goes off your fingertips; the crowd is so silent but you can hear the swish of the ball. You made the shot, you are the team's hero");
			System.out.println(" ");
		}

		if( choice2 == 2) {
			System.out.println("You pass to your teammate, he shoots the ball and sadly he misses. The game is now over and you lost  but you are not blamed as you played well.");
			System.out.println(" ");

		}

		choice3 = CYA.Level3( userChoice);
		if( choice3 == 1) {
			System.out.println(" You answer cockily, the coaches and teammates do not like this attitude and you end up being traded. You never ammount to the success you would've on your current team and you retire early");
			System.out.println("GAME OVER");
			System.exit(0);
		}

		if(choice3 == 2) {
			System.out.println("You answer humbly, the team chemistry continues to rise as the season progresses.");
			System.out.println(" ");

		}

		if( choice3 == 3) {
			System.out.println("You answer for your own benefit, due to your late effort in actually answering the question, the team still supports your brand and your salary with the company also increases.");
			System.out.println("");
		}

        choice4 = CYA.Level4( userChoice);
		if( choice4 == 1) {
			System.out.println(" You chose to go rock climbing alone. This is a bad decision to make, as since you are alone, there is no one to help you as you slip and fall to your doom");
			System.out.println("GAME OVER");
			System.exit(0);
		}

		if(choice4 == 2) {
			System.out.println("You chose to go clubing alone. This does not go well, as people see you in all your jewelery, some thugs inside of the club jump you, breaking your bones and ending your season.");
			System.out.println("GAME OVER");
			System.exit(0);

		}

		if( choice4 == 3) {
			System.out.println("You chose to go to eat with your teammates, this builds chemistry with your teammates and leads to a championship with your team.");
			System.out.println("YOU WIN");
		    System.exit(0);
		}
		
		if( choice4 == 4) {
			System.out.println("You stay to yourself on this day off, this allows you to focus on yourself as you prepare for the biggest games of your life.");
			System.out.println("This mindset allows you to help your team win the championship along with you winning finals MVP.");
			System.out.println("YOU WIN");
			System.exit(0);
		}

	}
}
