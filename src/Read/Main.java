package Read;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		File file =new File("demo.txt");
		
		try {
			Scanner scanner=new Scanner(file);
			while(scanner.hasNextLine()) {
				String string=scanner.nextLine();
				System.out.println(string);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Error");
		}
}
}
