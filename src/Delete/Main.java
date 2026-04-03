package Delete;

import java.io.File;

public class Main {

	public static void main(String[] args) {
		File file =new File("demo.txt");
		
		if (file.delete()) {
			System.out.println("File deleted");
		} else {
			System.out.println("file not found");

		}
	}
}
