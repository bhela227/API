package jsonFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class JsonFileReader {
	
	
	
	@Test
	public  void postWithJsonFile() throws IOException {
		
	//  /apple/src/test/java/resources/library_POST_Payload.json	
		
	String jsonPath = "src/test/java/resources/library_POST_Payload.json";  
	
	String payload = new String(Files.readAllBytes(Paths.get(jsonPath)));
	
	System.out.println("String Paylod: "+ payload);
	
	String baseUri = "https://rahulshettyacademy.com";
	String resourse = "Library/Addbook.php";
	
	//RestAssured.baseURI = baseUri;
	// .contentType(ContentType.JSON)
	String response = 
	given().log().all()
						.baseUri(baseUri).contentType(ContentType.JSON).body(payload)
	.when()  
						.post(resourse)
	.then().log().all()
						.statusCode(200).extract().asString();
			
	
	System.out.println("response is: "+ response);
	}
	

}
