package api;

import java.util.Iterator;
import java.util.Map;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class RestAssuredExample2 {
	/**
	 * Rest Assured" is a popular Java library used for testing and validating
	 * RESTful web services. It simplifies the process of making HTTP requests and
	 * assertions on the responses. Below is a basic example to help you get started
	 * with Rest Assured in Java.
	 * 
	 */

	public static void main(String[] args) throws Exception {

		// Base URI of the RESTful web service
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		// Capture the response
		Response response = RestAssured.get("/posts/1");

		// Print the response
		System.out.println("Response: " + response.asString());

		// Status Code
		int statusCode = response.getStatusCode();
		System.out.println("Status Code: " + statusCode);

		// Header

		String contentType = response.getHeader("Content-Type");
		System.out.println("Content-Type: " + contentType);

		// Response Body as String:

		String responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Response Body as JSON:
		String title = response.jsonPath().getString("title");
		System.out.println("Title: " + title);

		// Response Body as a Map:

		Map<String, Object> responseBodyMap = response.jsonPath().getMap("");
		System.out.println("Response Body as Map: " + responseBodyMap);

		// Iterate over the Map
		for (Map.Entry<String, Object> entry : responseBodyMap.entrySet()) {
			System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
		}

	}

}
