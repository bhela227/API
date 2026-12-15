package resources;

public class LibraryPayload {
	
	
	public static String get_POST_Payload() {
		
		String author = "hs2";
		
		return "{\r\n"
				+ "\"name\":\"Jia Docs\",\r\n"
				+ "\"isbn\":\"bc2232d\",\r\n"
				+ "\"aisle\":\"1227\",\r\n"
				+ "\"author\":\""+author+"\"\r\n"
				+ "}\r\n"
				+ "";
	}

}
