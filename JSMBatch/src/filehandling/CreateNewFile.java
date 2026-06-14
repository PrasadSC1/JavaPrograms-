package filehandling;

import java.io.File;
import java.io.IOException;

public class CreateNewFile {
	public static void main(String[] args) {
		File file = new File("Sample.txt");
		try {
			if (file.createNewFile()) {
				System.out.println("file created");
			} else
				System.out.println("failed");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
