package apple;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;



public class TestBook {
	
	
	
	@Test
	public void postBook() {
		
		String baseuri ="https://rahulshettyacademy.com";
		String resourse = "/Library/Addbook.php";
		
		// Payload using String
		String payload = "{\r\n"
				+ "\"name\":\"QA Automation\",\r\n"
				+ "\"isbn\":\"4547\",\r\n"
				+ "\"aisle\":\"78\",\r\n"
				+ "\"author\":\"JKONE\"\r\n"
				+ "}";
		//payload using object of Map0
		
		Map<String, Object> pl = new HashMap<>();
		
		pl.put("name", "QA Automation");
		pl.put("isbn", "4547");
		pl.put("aisle", "78");
		pl.put("author", "JKONE");
		
		
		
		
		String response = 
				
		given().log().all()
				.baseUri(baseuri).contentType(ContentType.JSON).body(pl)
		.when()
				.post(resourse)
		.then().log().all()
				.assertThat().statusCode(200)
				.assertThat().body("Msg", equalTo("Book Already Exists"))
				.body(matchesJsonSchemaInClasspath("apple/testBookPostSchema.json"))
				.extract().asString();
			
		System.out.println("Response is "+response);
		
		JsonPath jp = new JsonPath(response);
		
		String msg = jp.get("Msg");
		
		System.out.println("msg: "+ msg);
		
		Assert.assertEquals(msg,"Book Already Exists");
		
		
		
	}

}
