package pojo;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import org.testng.ITestContext;

import org.testng.annotations.Test;

public class DeSerializationDemo {

	@Test
	public void getAccessToken(ITestContext context) {

		String baseUri = "https://rahulshettyacademy.com";
		String resourse = "oauthapi/oauth2/resourceOwner/token";

		String client_id = "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com";
		String client_secret = "erZOWM9g3UtwNRj340YYaK_W";
		String grant_type = "client_credentials";
		String scope = "trust";

		String response = 
				
				given().baseUri(baseUri).formParam("client_id", client_id)
				.formParam("client_secret", client_secret).formParam("grant_type", grant_type).formParam("scope", scope)
				.when().post(resourse)
				.then().log().all().extract().asString();

		JsonPath jp = new JsonPath(response);

		String access_token = jp.getString("access_token");

		context.setAttribute("token", access_token);

		System.out.println("access_token is: " + access_token);

	}

	@Test(dependsOnMethods = "getAccessToken")
	public void responseToPojo(ITestContext context) {

		String baseUri = "https://rahulshettyacademy.com";
		String resourse = "https://rahulshettyacademy.com/oauthapi/getCourseDetails";
		String access_token = (String) context.getAttribute("token");

		BasePojo response = given().baseUri(baseUri).queryParam("access_token", access_token)
				.when().get(resourse)
				.then().log().all().extract().as(BasePojo.class);

		String instructor = response.getInstructor();

		System.out.println("instructor: " + instructor);

		// Courses c = new Courses();

		String courseName = response.getCourses().getWebAutomation().get(1).getCourseTitle();

		System.out.println("courseName: " + courseName);

	}

}
