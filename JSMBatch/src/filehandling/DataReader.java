package filehandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//create two files  
//in 1st file add String like" Hello I am (your name) "
//read the 1st file and copy the data into 2nd file 

public class DataReader {
	public static void main(String[] args) {
		try {
			FileReader fileReader = new FileReader("Sample.txt");
			int i;
			while ((i = fileReader.read()) != -1) {
				System.out.print((char) i);
			}
			fileReader.close();

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
