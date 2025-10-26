import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.Arrays;
import java.util.List;
public class Main{
	public static void main(String[] args) {
		game_manager gm = new game_manager();
		String save_data;
		play_game pg = new play_game();
		Scanner scan = new Scanner(System.in);

		String player_weapon = "wooden sword";
		System.out.print("Welcome adventurer! Please press enter to continue...");
		scan.nextLine();
		String x;
		while (true){ // runs file system
			int usr_choice = main_menu();
			if (usr_choice == 1) {
				String[] gameData = gm.continue_game(); // Get the array
				x = gameData[0];
				save_data = gameData[1];
				if (x.equals("successfull")){
					break;
				}
			} else if (usr_choice == 2) {
				String[] gameData = gm.new_game(); // Get the array
				x = gameData[0];
				save_data = gameData[1];
				if (x.equals("successfull")){
					break;
				}
			}
		}
		pg.play_game(save_data);
		
	}
	public static Integer main_menu() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Main Menu:\n1) Continue game\n2) New game\n3) Settings");
		int choice = scan.nextInt();
		return choice;
	}
	public static Integer new_game() {
		Scanner scan = new Scanner(System.in);
		System.out.print("New Game Loading");
		int count = 0;
		while (count != 5) {
			System.out.print(".");
			try {
				TimeUnit.SECONDS.sleep(1); // Sleep for 3 seconds
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			count ++;
		}
		return 5;
	}
}