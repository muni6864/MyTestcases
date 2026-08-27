package Demo1;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

public class HTTPMethodDemo {
	
	@Test
void getmethod(){
	
	given()
	
	.when()
	.get("https://reqres.in/api/users?id=11")	
	.then()
	.statusCode(200)
	.log().body();
	
	
	
	
}
	
	@Test
void postmethod(){
		
		HashMap data= new HashMap();
		data.put("id", 13);
		data.put("email", "muni@gmail.com");
		data.put("first_name", "Muni");
		data.put("last_namme", "raju");
	given()
	.contentType("application/json")
	.body(data)
	.when()
	.post("https://reqres.in/api/users")	
	.then()
	.statusCode(201)
	.log().body();
	
	
	
	
}
}
