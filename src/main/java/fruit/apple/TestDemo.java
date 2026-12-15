package fruit.apple;

import java.util.List;
import java.util.Map;

import io.restassured.path.json.JsonPath;
import net.datafaker.Faker;

public class TestDemo {
	
	public static void main(String[] args) {
	
	String jsonData = "{\"status\":\"OK\",\"place_id\":\"e30e7dab3aa88570d2c7521c53737ad2\",\"scope\":\"APP\"}";
			//"{\"status\": \"OK\", \"place_id\":\"abc123\"}";
	
		JsonPath jp = new JsonPath(jsonData);
	
		System.out.println(jp.getString("place_id"));
		
		Faker faker = new Faker();
		
		String address = faker.address().fullAddress();
		
		System.out.println(address);
		
		
		List<Map<String,Object>> parameterSets = List.of(
				Map.of("key", "qaclick123","place_id", "place_id1234")
				);
		
		for(Map<String, Object> set : parameterSets) {
			
			//System.out.println(set.get("key"));
			//System.out.println(set.entrySet());
			//System.out.println(set.keySet());
			System.out.println(set);
		}
		
	}

}
 