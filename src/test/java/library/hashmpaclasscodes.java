package library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class hashmpaclasscodes {
	
	
	public void method() {
		
		Map<String,Object> practice=new HashMap<>();
		practice.put("user", "vignesh");
		
		List<String> roles=new ArrayList<>();
		roles.add("admin");
		roles.add("editor");
		practice.put("roles", roles);
		
		Map<String,Object> prof=new HashMap<>();
		prof.put("email", "vignesh@example.com");
		prof.put("age", 28);
		practice.put("profile", prof);	
		
	#	
		Map<String,Object> use=new HashMap<>();
		use.put("user", "vignesh");
		
		Map<String,Object> book1=new HashMap<>();
		book1.put("title", "API Testing");
		book1.put("isbn", 123);
		
		Map<String,Object> book2=new HashMap<>();
		book2.put("title", "Java");
		book2.put("isbn", 456);
		
		List<Map<String, Object>> Allbooks=new ArrayList<>();
		Allbooks.add(book1);
		Allbooks.add(book2);
		
        use.put("books", Allbooks);
		
		
		
		
		
		
		
		
		
		
	}

}
