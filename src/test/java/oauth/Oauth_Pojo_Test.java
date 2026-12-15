package oauth;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojo.Api;
import pojo.BasePojo;
import pojo.Courses;
import pojo.WebAutomation;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

public class Oauth_Pojo_Test {

		@Test
		public void getOauthAccessToken(ITestContext context) {
			
		String baseUri = "https://rahulshettyacademy.com";
		String resourse = "oauthapi/oauth2/resourceOwner/token";
		
		//form-data
		
		String client_id = "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com";
		String client_secret = "erZOWM9g3UtwNRj340YYaK_W";
		String scope = "true";
		String grant_Type = "client_credentials";
		
		String response =
		given().log().all()
				.baseUri(baseUri)
				.formParam("client_id", client_id)
				.formParam("client_secret", client_secret)
				.formParam("grant_type", grant_Type)
				.formParam("scope", scope)
		.when().post(resourse)
		.then().log().all().statusCode(200).extract().asString();
			
		System.out.println("response: "+response);	
		
		
		JsonPath jp = new JsonPath(response);
		
		String access_token = jp.getString("access_token");
		
		System.out.println("access_token: "+ access_token);
		
		context.setAttribute("access_token", access_token);

		}
		
		@Test (dependsOnMethods = "getOauthAccessToken")
		public void getRequest(ITestContext context) {
			
			String access_token = (String)context.getAttribute("access_token");
			System.out.println("access token through Itestcontext: "+ access_token);
			String baseUri = "https://rahulshettyacademy.com";
			String resourse ="oauthapi/getCourseDetails";
			
			
			//de serialization to Java get methods
			
			BasePojo response = 
			given().log().all().baseUri(baseUri).queryParam("access_token", access_token)
			.when().get(resourse)
			.then().log().all().statusCode(200).extract().as(BasePojo.class);
			
			
			//System.out.println("get response: "+ response);
			
			//BasePojo bj = new BasePojo();
			
			String inst = 	response.getInstructor();
			System.out.println("getInstructor : "+inst);
			
			String linkedIn = 	response.getLinkedIn();
			System.out.println("getLinkedIn : "+linkedIn);
			
			String apiCourse = response.getCourses().getApi().get(1).getCourseTitle();
			
			System.out.println("apiCourse name : "+apiCourse);
			
			
			List<Api> apiCoursesList = response.getCourses().getApi();
			
			for(int i=0; i<apiCoursesList.size(); i++) {
				String coursetitle = apiCoursesList.get(i).getCourseTitle();
				String courseprice = apiCoursesList.get(i).getPrice();
				if("SoapUI Webservices testing".equals(coursetitle)) {
					System.out.println("Course "+coursetitle+" price is "+courseprice);
				}
			}
			
			List<WebAutomation>webAutoCourses = response.getCourses().getWebAutomation();
			
			System.out.println("Number of courses in WebAutomation= "+webAutoCourses.size());
			
			for(int i=0; i<webAutoCourses.size(); i++) {
				String coursetitle = webAutoCourses.get(i).getCourseTitle();
				
				System.out.println("WebAutomation course title : "+coursetitle);
			}
			
		
			
		}
		

	}



