package library;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class LibraryAPI {
	
public static void main(String[] args) {
	
		String base_uri = "https://rahulshettyacademy.com";
		String resource = "/Library/GetBook.php";
				//"Library/Addbook.php";
		
		String payload_POST = "{\r\n"
				+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "\"isbn\":\"bcd\",\r\n"
				+ "\"aisle\":\"227\",\r\n"
				+ "\"author\":\"John foe\"\r\n"
				+ "}\r\n"
				+ "";
		
		RestAssured.baseURI=base_uri;
		
		//given()
		//when()
		//then
		
		String response  = given().log().all().queryParam("AuthorName", "JKONE")
		.when().get(resource)
		.then().log().all().extract().asString();
		
		System.out.println("response: "+ response);
}
	
}
