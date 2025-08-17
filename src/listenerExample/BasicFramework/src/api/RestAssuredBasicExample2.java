package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RestAssuredBasicExample2 {
	public static void main(String[] args) {
		// Base URI of the RESTful web service
		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
		/*
		 * // GET request given(). when(). get("/posts/1"). then(). assertThat().
		 * statusCode(200). body("userId", equalTo(1)). body("id", equalTo(1)).
		 * body("title", notNullValue()). body("body", notNullValue());
		 * 
		 * // POST request given(). header("Content-Type", "application/json").
		 * body("{\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}"). when().
		 * post("/posts"). then(). assertThat(). statusCode(201). body("title",
		 * equalTo("foo")). body("body", equalTo("bar")). body("userId", equalTo(1));
		 * 
		 * // PUT request given(). header("Content-Type", "application/json").
		 * body("{\"id\":1,\"title\":\"foo\",\"body\":\"bar\",\"userId\":1}"). when().
		 * put("/posts/1"). then(). assertThat(). statusCode(200). body("title",
		 * equalTo("foo")). body("body", equalTo("bar")). body("userId", equalTo(1));
		 * 
		 * // DELETE request given(). when(). delete("/posts/1"). then(). assertThat().
		 * statusCode(200);
		 * 
		 * // Extracting and printing the response Response response = given(). when().
		 * get("/posts/1"). then(). extract(). response();
		 * 
		 * System.out.println("Response: " + response.asString());
		 * 
		 * // Extracting specific fields String title =
		 * response.jsonPath().getString("title"); System.out.println("Title: " +
		 * title);
		 * 
		 * // Validating response headers given(). when(). get("/posts/1"). then().
		 * assertThat(). header("Content-Type",
		 * equalTo("application/json; charset=utf-8"));
		 */

		RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

		given().get("/posts").then().assertThat().statusCode(200).body("userId", equalTo(1)).body("id", equalTo(1))
				.body("title", notNullValue()).body("body", notNullValue());

		/*
		 * given(). header("Content-Type", "application/json").
		 * body("{\"id\":1,\"title\":\"hp\",\"body\":\"probook\",\"userId\":1}").
		 * when(). post("/posts"). then(). assertThat(). statusCode(201);
		 * 
		 * Response response= given(). when(). get("/posts/1"). then().
		 * extract().response();
		 * 
		 * System.out.println(response.asString());
		 * 
		 */
	}
}
