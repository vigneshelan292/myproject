package library;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class mainclass {

	public static void main(String[] args) throws IOException {
		datadriven driven=new datadriven();
		ArrayList<String> arr=driven.getdata("ResAssured", "S.NO");
		
		
		
		RestAssured.baseURI="http://216.10.245.166";
		Map<String,String> payload=new HashMap<String,String>();
		payload.put("name", arr.get(1));
		payload.put("isbn", arr.get(2));
		payload.put("aisle", arr.get(3));
		payload.put("author", arr.get(4));
		
		
	String response=	given().header("Content-Type","application/json").body(payload).when().post("/Library/Addbook.php").then().extract().response().asString();
	System.out.println(response);
	JsonPath js=new JsonPath(response);
	String id=js.get("ID");
	System.out.println(id);
	
	
	
	
	
	
	
		
		

	}

}
