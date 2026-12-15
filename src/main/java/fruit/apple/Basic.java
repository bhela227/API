package fruit.apple;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Basic {
	public static void main(String[] args) {

		// given - all input detail
		// when - submit Api
		// then - validate the response
		String baseuri = "https://rahulshettyacademy.com";
		String resource = "maps/Api/place/add/json";
		String query = "";
		String body = "{\r\n" + "  \"location\": {\r\n" + "    \"lat\": -38.383494,\r\n" + "    \"lng\": 33.427362\r\n"
				+ "  },\r\n" + "  \"accuracy\": 50,\r\n" + "  \"name\": \"My Home Natomas\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3131\",\r\n" + "  \"address\": \"3204, Truxel Road, SMF\",\r\n"
				+ "  \"types\": [\r\n" + "    \"shoe park\",\r\n" + "    \"shop\"\r\n" + "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n" + "  \"language\": \"French-IN\"\r\n" + "}\r\n" + "";

		RestAssured.baseURI = baseuri;
		
	  
		  given().log().all().queryParam("key", "qaclick123").header("Content-Type",
		  "application/json").body(body) .when().post(resource)
		  .then().log().all().assertThat().statusCode(200)
		  .body("scope", equalTo("APP"))
		  .header("Server", "Apache/2.4.52 (Ubuntu)");
		 

	}
}
