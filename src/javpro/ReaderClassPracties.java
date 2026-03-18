package javpro;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReaderClassPracties {

	public static void main(String[] args) {
//		-----------------------------------------read with bufferReader---------------------------------
		BufferedReader reader = null;
		String textFile = "C:\\Users\\visha\\OneDrive\\Documents\\info.txt";
		File myFile = new File(textFile);
		try {
			FileReader fr = new FileReader(myFile);
			reader = new BufferedReader(fr);
			String line = null;
			while ((line =reader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//----------------------------------read with scanner------------------------------------------------------
		Scanner in = null ;
		try {
			in = new Scanner(myFile);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		int count =1;
		while (in.hasNextLine()) {
            String line = in.nextLine();
            System.out.println(count+line);
            count++;
        }
		
		in.close();

	}

}
