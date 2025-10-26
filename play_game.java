import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class play_game{
	String save_data;
	String cur_weapon;
	String cur_area;
	int cur_health = 20;
	int enemy_health;
	String enemy_name;
	int enemy_dp;
	int enemy_srate;
	int weapon_dp;
	String s_data;
	int hoarde_size;
	String next_weapon;
	List<List<String>> weapons = Arrays.asList( // format: name, dp
            Arrays.asList("Wooden sword", "2"),
			Arrays.asList("wooden spear", "3"),
			Arrays.asList("Iron dagger","5")
        );
        List<List<String>> enemies = Arrays.asList( // format: name, hp, dp, spawn %
            Arrays.asList("Zombie", "3", "1", "50"),
			Arrays.asList("Mutated zombie", "5", "2", "25"),
			Arrays.asList("Zombie brute","10", "3", "17")
        );
		List<List<String>> areas = Arrays.asList( // format: area num, name
            Arrays.asList("area1", "Wastelands"),
			Arrays.asList("area2", "Shopping mall"),
			Arrays.asList("area3","Tonbridge")
        );
	public void play_game(String save_data){
		this.save_data = save_data;
		String[] data = save_data.split(",");
		int count = 0;
		for (String i : data){
			if (count==0){
				cur_weapon = i;
			} else if (count==1){
				cur_area = i;
			} else {
				cur_weapon = "error";
				cur_area = "error";
			}
			count++;
		}
		if (cur_area.equals("area_1")) {
			area1();
		} else if (cur_area.equals("area_2")) {
			area2();
		} else if (cur_area.equals("area_3")) {
			area3();
		}
	}
	public void area1(){
		Scanner scan = new Scanner(System.in);
		cur_weapon = "Wooden sword";
		System.out.println("You find yourself stuck in a baron wasteland crawling with the infected, you have a "+cur_weapon+" in your hand and the undying human spirit, press enter to continue...");
		String inp = scan.nextLine();
		generation();
	}
	public void area2(){
		Scanner scan = new Scanner(System.in);
		System.out.println("You find yourself stuck in a shopping mall crawling with the infected, you have a "+cur_weapon+" in your hand and the undying human spirit, press enter to continue...");
		String inp = scan.nextLine();
		generation();
	}
	public void area3(){
		Scanner scan = new Scanner(System.in);
		System.out.println("You find yourself stuck in a baron wasteland called 'tonbridge' crawling with the infected, you have a "+cur_weapon+" in your hand and the undying human spirit, press enter to continue...");
		String inp = scan.nextLine();
		generation();
	}
	public void attack(){
		Random rand = new Random();
		Scanner scan = new Scanner(System.in);
		System.out.println("There is a hoarde coming your way!");
		if (enemy_name.equals("Zombie")){
			System.out.println("A Zombie lunges at you!");
		} else if (enemy_name.equals("Mutated zombie")){
			System.out.println("You catch a Mutated zombie's eye!");
		} else if (enemy_name.equals("Zombie brute")){
			System.out.println("A zombie brute lumbers towards you!");
		} else {
			System.out.println("error");
		}
		while (enemy_health != 0){
			System.out.println("What will you do?\n1) Attack\n2) Dodge");
			int usr_choice = scan.nextInt();
			if (usr_choice==1){
				int chance = rand.nextInt(11);
				if (chance < 7){
					System.out.println("Your attack was successfull!\n You dealt -"+weapon_dp+" to the "+enemy_name);
					enemy_health = enemy_health - weapon_dp;
					System.out.println("Enemy health now at "+enemy_health);
				} else {
					System.out.println("The attack was not successfull!");
					int ch = rand.nextInt(11);
					System.out.println("The "+ enemy_name +" lunges for an attack");
					if (ch > 5){
						System.out.print("The "+enemy_name+"'s attack was successfull!");
						cur_health = cur_health - enemy_dp;
					} else {
						System.out.println("The "+enemy_name+" missed!");
					}
				}
			} else if (usr_choice==2){
				System.out.println("The "+enemy_name+" lurches forward ready to attack!");
				int cha = rand.nextInt(11);
				if (cha < 5){
					cur_health = cur_health - enemy_dp;
					System.out.println("You were hit! The enemy dealt -"+enemy_dp+" to you, Your health is now "+cur_health);
				} else {
					System.out.println("The "+enemy_name+" missed!");
				}
			}
		}
		hoarde_size --;
		int drop = rand.nextInt(10);
		if (drop > 8){
			System.out.println("Whats this, a new weapon?\n There is a "+next_weapon+" laying infront of you! Would you like to pick it up? (you will loose your current weapon) yes/no:");
			String choi = scan.nextLine();
			if (choi.equals("yes")){
				cur_weapon = next_weapon;
				System.out.println("You are now using a "+cur_weapon);
				
			} else {
				System.out.println("Fine, your loss");
			}
		}
	}
	public void generation(){
		game_manager gma = new game_manager();
		Random rand = new Random();
		if (cur_area.equals("area_1")){
			hoarde_size = rand.nextInt(3);
		} else if (cur_area.equals("area_2")){
			hoarde_size = rand.nextInt(5);
			s_data = cur_weapon + "\n" + cur_area;
			gma.game_save(s_data);
		} else if (cur_area.equals("area_3")){
			hoarde_size = rand.nextInt(10);
			s_data = cur_weapon + "\n" + cur_area;
			gma.game_save(s_data);
		} else {
			System.out.println("error loading area :"+cur_area);
		}
		while (hoarde_size != -1){
			int enemy_choice = rand.nextInt(3);
			List<String> enemy_type = enemies.get(enemy_choice); // Get the chosen enemy
			enemy_name = enemy_type.get(0); // Print the enemy's name
			enemy_health = Integer.parseInt(enemy_type.get(1)); // Print the enemy's name
			enemy_dp = Integer.parseInt(enemy_type.get(2));
			enemy_srate = Integer.parseInt(enemy_type.get(3));
			List<String> weapon_type = null;
			int x = 0;
			for (List<String> weapon : weapons) {
				if (weapon.get(x).equals(cur_weapon)) { // Check if the name matches
					weapon_type = weapon;
					next_weapon = weapon.get(x+1);
					break;
				}
			}
			weapon_dp = Integer.parseInt(weapon_type.get(1));
			attack();
			//System.out.println(enemy_name + enemy_hp + enemy_dp + enemy_srate);
		}
	}
}