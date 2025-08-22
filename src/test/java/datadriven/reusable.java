package datadriven;

import java.io.File;
import java.io.IOException;

public class reusable {
	
	public static File getpth() {
		
		File f1=new File("C:\\Users\\New\\Documents\\Book1.xlsx");
		if(f1.exists()) {
			System.out.println(f1.getAbsolutePath());
			
		}
		else {
			
			System.out.println("missing file path");
		}
		return f1;
		
		
	}
	
	public static void main(String[] args) {
		
		getpth();
	}
}
