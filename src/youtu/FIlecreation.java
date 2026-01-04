package youtu;

import java.io.File;
import java.io.IOException;

class Aze{
	
	
  static void hello() {
		System.out.println("hello");
	 hello();
	}
	
	
}


public class FIlecreation {
	public static void main(String[] args) {
		
		Aze.hello();

	File file=new File("C:\\Users\\moham\\Documents\\Object");
	file.mkdir();
	
	File file1=new File("C:\\Users\\moham\\Documents\\Object\\hello.txt");
	
	try {
	file1.createNewFile();
	}
	catch(IOException ex) {
		ex.printStackTrace();
	}
	
	
	
	}

}
