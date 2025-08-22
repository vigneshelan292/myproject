package library;

import java.io.File;

public class datafile {
	
	public static File getdatafile() {
		
		File f1=new File("C:\\Users\\New\\Documents\\Restassured.xlsx");
		if(f1.exists()) {
			System.out.println(f1.getAbsolutePath());
			return f1;
		}else {
			System.out.println("Fileuploadfailed");
			return null;
		}
		
		
		
	}
	
	public static void main(String[] args) {
		
		getdatafile();
	}
	
	

}
