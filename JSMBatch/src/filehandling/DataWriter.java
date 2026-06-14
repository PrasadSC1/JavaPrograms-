package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class DataWriter {
	public static void main(String[] args) {
		try {
			FileWriter fileWriter = new FileWriter("Sample.txt");

			fileWriter.write("Hello world");
			fileWriter.close();
			System.out.println("data added");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
