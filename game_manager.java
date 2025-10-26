import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class game_manager{
	String file_name;
	String s_data;
	public String[] continue_game(){
		Scanner scan = new Scanner(System.in);
		String game_prog = "";
		File folder = new File("save_files/"); // Change to your folder path

        String[] files = folder.list(); // Get list of file names
		System.out.println("Which save file would you like to use?");
        if (files != null) {
            for (String fileName : files) {
                System.out.println(fileName);
            }
        } else {
            System.out.println("No currently saved games please make a new one");
        }
		file_name = scan.nextLine();
		try {
            File file = new File("save_files/"+file_name+".txt"); // File object
            Scanner scanner = new Scanner(file); // Scanner to read the file
			int count = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine(); // Read line
				if (count== 0){
					game_prog = game_prog + line;
					count ++;
				} else {
					game_prog = game_prog +","+ line;
				}
            }

            scanner.close(); // Close the scanner
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            //e.printStackTrace();
        }
		return new String[]{"successfull", game_prog};
		
	}
	public String[] new_game(){
		Scanner scan = new Scanner(System.in);
		String game_prog = "";
		System.out.println("Enter name for save file:");
		file_name = scan.nextLine();
		try (FileWriter writer = new FileWriter("save_files/"+file_name+".txt")) {
			String text = "Wooden sword"+"\n"+"area_1";
            writer.write(text); // Write text
            System.out.println("Successfully created save file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
		try {
            File file = new File("save_files/"+file_name+".txt"); // File object
            Scanner scanner = new Scanner(file); // Scanner to read the file
			int count = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine(); // Read line
				if (count== 0){
					game_prog = game_prog + line;
					count ++;
				} else {
					game_prog = game_prog +","+ line;
				}
            }

            scanner.close(); // Close the scanner
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        }
		return new String[]{"successfull", game_prog};
	}
	public void game_save(String s_data){
		this.s_data = s_data;
		try (FileWriter writer = new FileWriter("save_files/"+file_name+".txt")) {
			String text = s_data;
            writer.write(text); // Write text
            System.out.println("Successfully created save file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
	}
}