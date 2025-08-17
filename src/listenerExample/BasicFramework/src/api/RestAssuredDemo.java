package api;

import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredDemo {

	static String baseURI = "https://opensource-demo.orangehrmlive.com/web/index.php";
	static String loginAPI = "/auth/validate";
	static String authorization;
	static Response response;

	/**
	 * Method for creating the connection on staging
	 */

	public static void createConnection(String username, String password) {
		try {

//				RestAssured.proxy("192.168.50.7", 3128);
			RestAssured.baseURI = baseURI;
			RequestSpecification request = RestAssured.given().formParam("username", username)
					.formParam("password", password)
					// .formParam("_token",
					// "a02258b13cf048db.79brNJkSFVnx4R2CCNKqlNvbEkOvSLRlDXzLxtTt9As.15WsTs1BWmyIo1y3XIjb-IyYfSLNeOMnWA2tp5afmXyFv5hV6lx8NZ-jWA")
					.relaxedHTTPSValidation().request();

			response = request.post(loginAPI);
			System.out.println("Status code: " + response.statusCode());

			System.out.println("Header >>>>" + response.getHeaders());
			if (response.getStatusCode() != 302) {
				System.out.println("Oranege HRM Server is down");
				System.exit(0);
			} else {
				System.out.println("Orange HRM Server Response is: " + response.getStatusCode());
			}

			authorization = response.getCookies().toString().replaceAll("}", "").replace("{", "");
			System.out.println("authorization: " + authorization);
			System.out.println("Cookies: " + response.getCookies());

		} catch (Exception e) {
			e.printStackTrace();
			e.getMessage();
			System.out.println("Unable to create connection" + e.getMessage());
			System.exit(0);
			e.getMessage();

		}
	}

	public static Response getResponseObjectOfPOSTApi() {
		try {

			String api = "/api/v2/leave/leave-requests";
			String payload = "{\"leaveTypeId\":7,\"fromDate\":\"2024-04-25\",\"toDate\":\"2024-04-25\",\"comment\":null,\"duration\":{\"type\":\"full_day\"}}\n"
					+ "";
			RequestSpecification request = RestAssured.given().accept(ContentType.JSON).contentType(ContentType.JSON)
					.body(payload).header("Cookie", "orangehrm=3a2b23abd4fe542f4814ee3c4b149e57")
					.header("Accept", "application/json, text/plain, */*").relaxedHTTPSValidation().request();

			response = request.post(api);

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
			System.out.println(
					"Unable to get response of Post call due to unexpected condition occured in method getResponseObjectOfPOSTApi."
							+ e.getMessage());
			response = null;
		}

		return response;
	}

	@Test
	public static void validatePOSTApi() {
		try {
			createConnection("Admin", "admin123");

			String api = "/api/v2/leave/leave-requests";
			String payload = "{\"leaveTypeId\":7,\"fromDate\":\"2024-04-30\",\"toDate\":\"2024-04-30\",\"comment\":null,\"duration\":{\"type\":\"full_day\"}}\n"
					+ "";
			RestAssured.given().accept(ContentType.JSON).contentType(ContentType.JSON).body(payload)
					.header("Cookie", "orangehrm=ac5b8345eba448cace40b2bf9803d6f0")
					.header("Accept", "application/json, text/plain, */*").relaxedHTTPSValidation().when().post(api)
					.then().statusCode(200);

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
			System.out.println(
					"Unable to get response of Post call due to unexpected condition occured in method getResponseObjectOfPOSTApi."
							+ e.getMessage());
			response = null;
		}

	}

	@Test
	public static void validatePOSTApi2() {
		try {
			createConnection("Admin", "admin123");

			String api = "/api/v2/leave/leave-requests";
			String payload = "{\"leaveTypeId\":7,\"fromDate\":\"2024-04-30\",\"toDate\":\"2024-04-30\",\"comment\":null,\"duration\":{\"type\":\"full_day\"}}\n"
					+ "";
			RestAssured.given().accept(ContentType.JSON).contentType(ContentType.JSON).body(payload)
					.header("Cookie", "orangehrm=ac5b8345eba448cace40b2bf9803d6f0")
					.header("Accept", "application/json, text/plain, */*").relaxedHTTPSValidation().when().post(api)
					.then().statusCode(200);

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
			System.out.println(
					"Unable to get response of Post call due to unexpected condition occured in method getResponseObjectOfPOSTApi."
							+ e.getMessage());
			response = null;
		}

	}

	public static Response getResponseObjectOfGETApiURL() {
		try {
			String api = "/api/v2/leave/holidays";
			String parameters = "?fromDate=2024-01-01&toDate=2024-12-31";

			RequestSpecification request = RestAssured.given().accept(ContentType.JSON)
					.header("Content-Type", "x-www-form-urlencoded")
					.header("Cookie", "orangehrm=ac5b8345eba448cace40b2bf9803d6f0")
					.header("Accept-Encoding", "gzip, deflate, br, zstd")
					.header("Accept", "application/json, text/plain, */*").request();

			response = request.get(api + parameters);
			System.out.println("Headers: " + response.getHeaders());
			return response;

		} catch (Exception e) {
			e.getMessage();
			e.printStackTrace();
			System.out.println(
					"Unable to get response of GET call due to unexpected condition occured in method getResponseObjectOfGETApi."
							+ e.getMessage());
			response = null;
		}
		return response;
	}

	public static void main(String[] args) {

		createConnection("Admin", "admin123");

		// Response response = getResponseObjectOfGETApiURL();
		// System.out.println("Response of get API is: "+response.asString());
		// System.out.println("Status code get API is: "+response.getStatusCode());
//		 response = getResponseObjectOfPOSTApi();
//		System.out.println("Response of post API is: "+response.asString());
//		System.out.println("Status code post API is: "+response.getStatusCode());
//		
//	validatePOSTApi();
//	validatePOSTApi();

	}

}
