

/**
 * POST (add)	PUT(<p4>Update</p4>) GET	DELETE	 	
 */


package fruit.apple;
import payload.Payload;
import utils.ReUsableMethods;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;


public class Basic2 {
	public static void main(String[] args) {
		
		ReUsableMethods rm = new ReUsableMethods();

		// given - all input detail
		// when - submit Api
		// then - validate the response
		String baseuri = "https://rahulshettyacademy.com";
		String resourcePOST = "maps/Api/place/add/json";
		String query = "";
		
		/**
		 * pay load is in getPayloadPOST() method of Payload class
		 */
		String payloadPOST = Payload.getPayloadPOST();
		
		RestAssured.baseURI = baseuri;
		
		String response =	
		  given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		  .body(payloadPOST) 
		  .when().post(resourcePOST)
		  .then().log().all().assertThat().statusCode(200)
		  .body("scope", equalTo("APP"))
		  .header("Server", "Apache/2.4.52 (Ubuntu)").extract().asString();
		
			System.out.println("Response is: "+response);
			
			//JsonPath js = new JsonPath(response);
			JsonPath js = rm.rawToJson(response);
			
			String place_id =  js.getString("place_id");
			
			System.out.println("Place ID is = "+place_id);  
			
			//PUT update
			
			String payloadPUT = Payload.getPayloadPUT(place_id);
			String resourcePUT = "/maps/Api/place/update/json";
			System.out.println("Put Payload is: "+payloadPUT);
			
			//JsonPath jp = new JsonPath(payloadPUT);
			JsonPath jp = rm.rawToJson(payloadPUT);
			
			
			String expectedAddress = jp.getString("address");
			
			System.out.println("expectedAddress: "+ expectedAddress);
			
			
			String putResponse= given().log().all()
				.queryParams("key", "qaclick123")
				.queryParam("place_id", place_id)
				.header("Content-Type","application/json")
				.body(payloadPUT)
			.when().put(resourcePUT)
			.then().log().all().assertThat().statusCode(200).assertThat().body("msg", equalTo("Address successfully updated"))
			.extract().response().asString();
			
			System.out.println("put response"+putResponse);
			
			
			//GET
			
			String resourceGET = "maps/Api/place/get/json";
			
			String actualAddress="";
			
			String getResponse = given().log().all()
					.queryParams("key", "qaclick123")
					.queryParam("place_id", place_id)
					.header("Content-Type","application/json")
				.when().get(resourceGET)
				.then().log().all().assertThat().statusCode(200).assertThat().body("address", equalTo(expectedAddress))
				.extract().response().asString();
			
			//jp = new JsonPath(getResponse); 
			jp = rm.rawToJson(getResponse); 
		
			actualAddress = jp.getString("address");
			
			Assert.assertEquals(actualAddress, expectedAddress);
			
			System.out.println("get actual address; "+ actualAddress);
			
			System.out.println("get response json: "+ getResponse);
		
	}
}
