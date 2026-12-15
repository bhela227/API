package pojo;

import io.restassured.RestAssured;
import pojo_map.Location;
import pojo_map.Map;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

public class SerializationMapDemo {
	
	
	@Test
	public void serializationMapPOST() {
		
		Map map = new Map();
		
		map.setAccuracy(50);
		map.setAddress("1800, Truxel Road, SMF");
		map.setLanguage("English");
		map.setName("Hello Home");
		map.setPhone_number("(+91) 983 893 3131");
		map.setWebsite("http://google.com");
		
		List<String> mylist = Arrays.asList("one","two");
		map.setTypes(mylist);
		
		
		Location loc = new Location();
		
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		
		map.setLocation(loc);
		
		//https://rahulshettyacademy.com/maps/api/place/add/json?key=qaclick123
		String baseUri = "https://rahulshettyacademy.com";
		String resourse = "maps/api/place/add/json";
		
		
		String response =
		given().log().all().baseUri(baseUri).queryParam("key", "qaclick123").body(map)
		.when().post(resourse)
		.then().log().all().assertThat().statusCode(200).extract().asString();
		
		
		System.out.println("response is: "+ response);
		
	}
	
	
	

}
