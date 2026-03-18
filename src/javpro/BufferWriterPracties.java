package javpro;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriterPracties {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File myfile = new File("demo.txt");
		FileWriter Wr;
		try {
			Wr = new FileWriter(myfile);
			try (BufferedWriter writer = new BufferedWriter(Wr)) {
				writer.write("this is first line");
				writer.newLine();
				writer.write("this is 2nd line");
				writer.newLine();
				writer.write("this is 3rd line");
				writer.newLine();
				writer.write("GG");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		

	}

}
