package datadriven;

import java.io.IOException;
import java.util.ArrayList;

public class mainclass {

	public static void main(String[] args) throws IOException {
		
		exceldatadriven driven=new exceldatadriven();
		ArrayList<String> mainoutput=driven.getdata("addprofile");
		System.out.println(mainoutput.get(0));
		System.out.println(mainoutput.get(1));
		System.out.println(mainoutput.get(2));
		System.out.println(mainoutput.get(3));
	}

}
