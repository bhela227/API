package library;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDemo {

	@DataProvider(name = "bookName")
	public Object[] bookNames() {

		return new Object[] { "Math", "Chem" };
	}

	@Test(dataProvider = "bookName")
	public void dataProviderDemo(String bk) {

		System.out.println("book name: " + bk);

	}

	@DataProvider(name = "bookName2")
	public Object[][] bookNames2() {

		return new Object[][] { { "One", "1" }, { "two", "2" }, };
	}

	@Test(dataProvider = "bookName2")
	public void dataProviderDemo2(String s1, String s2) {

		System.out.println("Value1:  " + s1 + " Value2: " + s2);

	}

	@DataProvider(name = "bookName3")
	public Object[] bookNames3() {

		return new Object[] { new String[] { "one", "two" }, new String[] { "three", "four" } };
	}

	@Test(dataProvider = "bookName3")
	public void dataProviderDemo2(String[] s1) {
		for (String s : s1) {
			System.out.println("bookname3 = " + s);
		}

	}

	/**
	 * Array.asList("v1", "v2", "v3")
	 * 
	 * @return
	 */

	@DataProvider(name = "listData")
	public Object[][] getListData() {

		return new Object[][] { { Arrays.asList("Java", "Python", "Selenium") },
				{ Arrays.asList("RestAssured", "TestNG", "Maven") } };
	}

	@Test(dataProvider = "listData")
	public void listTest(List<String> skills) {

		for (String skill : skills) {
			System.out.println(skill);
		}
	}

	/**
	 * Map
	 * 
	 * @return
	 */
	@DataProvider(name = "mapData")
	public Object[][] getMapData() {

		Map<String, String> user1 = new HashMap<>();

		user1.put("username", "admin");
		user1.put("password", "pass123");
		user1.put("role", "QA");

		Map<String, String> user2 = new HashMap<>();

		user2.put("username", "john");
		user2.put("password", "test123");
		user2.put("role", "Developer");

		return new Object[][] { { user1 }, { user2 } };
	}

	@Test(dataProvider = "mapData")
	public void mapTest(Map<String, String> user) {

		String username = user.get("username");
		String password = user.get("password");
		String role = user.get("role");

		System.out.println(username);
		System.out.println(password);
		System.out.println(role);
	}

	/**
	 * Object[][] passing multiple different data types This is particularly
	 * important for interviews.
	 * 
	 * You can pass Strings, Integers, Booleans, Arrays, Lists, and Maps together.
	 */

	@DataProvider(name = "mixedData")
	public Object[][] getMixedData() {

		List<String> skills = Arrays.asList("Java", "Selenium");

		Map<String, String> credentials = new HashMap<>();

		credentials.put("username", "admin");
		credentials.put("password", "pass123");

		return new Object[][] { { "Harpreet", 30, true, new String[] { "QA", "Automation" }, skills, credentials } };
	}

	@Test(dataProvider = "mixedData")
	public void mixedTest(String name, Integer age, Boolean active, String[] departments, List<String> skills,
			Map<String, String> credentials) {

		System.out.println(name);
		System.out.println(age);
		System.out.println(active);

		System.out.println(Arrays.toString(departments));
		System.out.println(skills);
		System.out.println(credentials);
	}

	/**
	 * Object[] – One-dimensional DataProvider You can also use Object[] when your
	 * test method takes only one parameter.
	 */

	@DataProvider(name = "singleData")
	public Object[] getData() {

		return new Object[] { "Java", "Python", "Selenium" };
	}

	@Test(dataProvider = "singleData")
	public void languageTest(String language) {

		System.out.println(language);
	}
	
	/**
	 * Object[][] – Two-dimensional DataProvider You can also use Object[] when your
	 * test method takes only one parameter.
	 */

	@DataProvider(name = "singleData2")
	public Object[][] getData1() {

		return new Object[][] { {Arrays.asList("Java", "Python", "Selenium")} };
	}

	@Test(dataProvider = "singleData2")
	public void languageTest2(List<String> language) {

		System.out.println(language);
	}

}
