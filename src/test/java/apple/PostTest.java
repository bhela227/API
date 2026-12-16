package apple;

import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Then;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import resources.LibraryPayload;

public class PostTest {
	
	
	@Test (enabled = false)
	public void addBook() {
		String payload = LibraryPayload.get_POST_Payload();	
		//String baseURI = "http://216.10.245.166";
		String baseURI = "https://rahulshettyacademy.com";
		String resourse = "Library/Addbook.php";
		String response =
		given().log().all().baseUri(baseURI).header("Content-Type","application/json").body(payload)
		.when().post(resourse)
		.then().log().all().statusCode(200).extract().asString();
		System.out.println("response is ="+response);
		
	}
	
	
	@Test
	public void getBook() {
			
		String baseURI = "http://216.10.245.166";
		String resource = "Library/GetBook.php";
		String response =
		
				given().log().all().baseUri(baseURI).queryParam("AuthorName", "hs2").header("Content-Type", "application/json")
				.when().get(resource)
				.then().log().all().statusCode(200).extract().asString();
		
		System.out.println("get response is: "+ response);
		
	}
	
	
	

}
