package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestAssuredExample1 {

	/**
	 * given() : Prepares the request. when() : Specifies the HTTP method (GET in
	 * this case) and the endpoint. then() : Starts the response validation.
	 * assertThat() : Adds assertions to validate the response. statusCode(200) :
	 * Asserts that the HTTP status code is 200.
	 * 
	 */

	public static void main(String[] args) {
		// Base URI of the RESTful web service
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		// Make a GET request to /posts/1 and validate the response
		RestAssured.given().when().get("/posts/1").then().assertThat().statusCode(200);

		// POST Request:
		RestAssured.given().header("Content-Type", "application/json")
				.body("{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}").when().post("/posts").then().assertThat()
				.statusCode(201);

		// PUT Request:

		RestAssured.given().header("Content-Type", "application/json")
				.body("{\"id\":1,\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}").when().put("/posts/1").then()
				.assertThat().statusCode(200);

		// DELETE Request:

		RestAssured.given().when().delete("/posts/1").then().assertThat().statusCode(200);

	}

}
