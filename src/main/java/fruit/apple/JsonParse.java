package fruit.apple;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import io.restassured.path.json.JsonPath;
import payload.Payload;
import utils.ReUsableMethods;

public class JsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String jsonPayload = Payload.getPayload();
		ReUsableMethods rm = new ReUsableMethods();
		JsonPath j = rm.rawToJson(jsonPayload);
		
		System.out.println(j.getString("dashboard.website")); // getting value from json
		
		System.out.println(j.getString("courses[1].price")); // getting value from json
		
		System.out.println(j.getInt("courses.size()")); // size of array in json file
		
		System.out.println(j.getInt("courses[1].price"));
		
		System.out.println(j.getString("courses[0].title"));
		
		int arraySize = j.getInt("courses.size()");
		
		System.out.println("arraySize="+arraySize);
		
		for(int i=0; i < arraySize;i++) {
			String title = j.getString("courses["+i+"].title").strip();
			System.out.println("title is = "+title);
			System.out.println("RPA".equals(title));
			if("RPA".equals(title)) {
				System.out.println("inLoop");
				int copies = j.getInt("courses["+i+"].copies");
				System.out.println("copies: "+copies);
				break;
			}
		}
		
	
		

	}

}
