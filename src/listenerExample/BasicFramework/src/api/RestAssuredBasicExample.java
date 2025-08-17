package api;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RestAssuredBasicExample {

	/**
	 * Rest Assured" is a popular Java library used for testing and validating
	 * RESTful web services. It simplifies the process of making HTTP requests and
	 * assertions on the responses. Below is a basic example to help you get started
	 * with Rest Assured in Java.
	 * 
	 */

	/**
	 * given() : Prepares the request. when() : Specifies the HTTP method (GET in
	 * this case) and the endpoint. then() : Starts the response validation.
	 * assertThat() : Adds assertions to validate the response. statusCode(200) :
	 * Asserts that the HTTP status code is 200.
	 * 
	 */

	public static void main(String[] args) {
		// Base URI of the RESTful web service
		/*
		 * RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
		 * 
		 * // Make a GET request to /posts/1 and validate the response given(). when().
		 * get("/posts/1"). then(). assertThat(). statusCode(200). body("userId",
		 * equalTo(1)). body("id", equalTo(1)). body("title", notNullValue()).
		 * body("body", notNullValue());
		 */
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		given().when().get("/posts/1").then().assertThat().statusCode(200).body("userId", equalTo(1))
				.body("id", equalTo(1)).body("title", notNullValue()).body("body", notNullValue());

	}
}
