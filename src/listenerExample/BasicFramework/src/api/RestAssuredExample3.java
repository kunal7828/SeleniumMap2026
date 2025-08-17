package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestAssuredExample3 {

	/**
	 * Extracting and Validating Response Data
	 */

	public static void main(String[] args) {
		// Base URI of the RESTful web service
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		// Extracting the Response:

		Response response = RestAssured.given().when().get("/posts/1").then().extract().response();

		System.out.println("Response: " + response.asString());

		// Extracting Specific Fields:

		String title = response.jsonPath().getString("title");
		System.out.println("Title: " + title);

		// Validating Response Headers:

		RestAssured.given().when().get("/posts/1").then().assertThat();
		// header("Content-Type", equalTo("application/json; charset=utf-8"));

	}

}
