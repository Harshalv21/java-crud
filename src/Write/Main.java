package Write;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		File file =new File("demo.txt");
		
		try {
			FileWriter fileWriter=new FileWriter(file);
			fileWriter.write("Hello Sir");
			fileWriter.close();
			System.out.println("Data Inserted....");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("cannot insert data");
		}
		
	}
}
